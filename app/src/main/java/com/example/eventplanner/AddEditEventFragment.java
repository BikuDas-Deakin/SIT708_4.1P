package com.example.eventplanner;

import android.app.*;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.*;
import android.widget.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.*;

public class AddEditEventFragment extends Fragment {
    private EventViewModel viewModel;
    private TextInputEditText etTitle, etLocation;
    private Spinner spinnerCategory;
    private TextView tvSelectedDateTime;
    private final Calendar selectedCalendar = Calendar.getInstance();
    private boolean dateSelected = false, timeSelected = false;
    private int editEventId = -1;

    private static final SimpleDateFormat DATE_FORMAT =
            new SimpleDateFormat("EEE, dd MMM yyyy  hh:mm a", Locale.getDefault());
    private static final String[] CATEGORIES =
            {"Work", "Social", "Travel", "Health", "Education", "Personal", "Other"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_edit_event, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(EventViewModel.class);

        etTitle = view.findViewById(R.id.et_title);
        etLocation = view.findViewById(R.id.et_location);
        spinnerCategory = view.findViewById(R.id.spinner_category);
        tvSelectedDateTime = view.findViewById(R.id.tv_selected_datetime);
        Button btnPickDate = view.findViewById(R.id.btn_pick_date);
        Button btnPickTime = view.findViewById(R.id.btn_pick_time);
        Button btnSave = view.findViewById(R.id.btn_save);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_item, CATEGORIES);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(spinnerAdapter);

        if (getArguments() != null) editEventId = getArguments().getInt("eventId", -1);

        if (editEventId != -1) {
            viewModel.loadEventById(editEventId);
            viewModel.getSelectedEvent().observe(getViewLifecycleOwner(), event -> {
                if (event != null && event.getId() == editEventId) {
                    etTitle.setText(event.getTitle());
                    etLocation.setText(event.getLocation());
                    for (int i = 0; i < CATEGORIES.length; i++) {
                        if (CATEGORIES[i].equals(event.getCategory())) { spinnerCategory.setSelection(i); break; }
                    }
                    selectedCalendar.setTimeInMillis(event.getDateTimeMillis());
                    dateSelected = timeSelected = true;
                    tvSelectedDateTime.setText(DATE_FORMAT.format(new Date(event.getDateTimeMillis())));
                    btnSave.setText("Update Event");
                }
            });
        }

        btnPickDate.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            DatePickerDialog dialog = new DatePickerDialog(requireContext(),
                    (dp, year, month, day) -> {
                        selectedCalendar.set(year, month, day);
                        dateSelected = true;
                        updateDisplay();
                    },
                    now.get(Calendar.YEAR), now.get(Calendar.MONTH), now.get(Calendar.DAY_OF_MONTH));
            dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            dialog.show();
        });

        btnPickTime.setOnClickListener(v -> {
            Calendar now = Calendar.getInstance();
            new TimePickerDialog(requireContext(),
                    (tp, hour, minute) -> {
                        selectedCalendar.set(Calendar.HOUR_OF_DAY, hour);
                        selectedCalendar.set(Calendar.MINUTE, minute);
                        selectedCalendar.set(Calendar.SECOND, 0);
                        timeSelected = true;
                        updateDisplay();
                    },
                    now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false).show();
        });

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText() != null ? etTitle.getText().toString().trim() : "";
            String location = etLocation.getText() != null ? etLocation.getText().toString().trim() : "";
            String category = spinnerCategory.getSelectedItem().toString();

            if (TextUtils.isEmpty(title)) {
                Snackbar.make(view, "Title is required", Snackbar.LENGTH_SHORT).show(); return;
            }
            if (!dateSelected || !timeSelected) {
                Snackbar.make(view, "Please select a date and time", Snackbar.LENGTH_SHORT).show(); return;
            }
            if (selectedCalendar.getTimeInMillis() <= System.currentTimeMillis()) {
                Snackbar.make(view, "Date/time must be in the future", Snackbar.LENGTH_SHORT).show(); return;
            }

            Event event = new Event(title, category, location, selectedCalendar.getTimeInMillis());
            if (editEventId == -1) {
                viewModel.insert(event);
                Snackbar.make(view, "Event saved!", Snackbar.LENGTH_SHORT).show();
            } else {
                event.setId(editEventId);
                viewModel.update(event);
                Snackbar.make(view, "Event updated!", Snackbar.LENGTH_SHORT).show();
            }
            Navigation.findNavController(view).navigate(R.id.action_addEditEventFragment_to_eventListFragment);
        });
    }

    private void updateDisplay() {
        if (dateSelected && timeSelected) {
            tvSelectedDateTime.setText(DATE_FORMAT.format(selectedCalendar.getTime()));
        } else if (dateSelected) {
            tvSelectedDateTime.setText(new SimpleDateFormat("EEE, dd MMM yyyy", Locale.getDefault())
                    .format(selectedCalendar.getTime()) + " (pick a time)");
        }
    }
}