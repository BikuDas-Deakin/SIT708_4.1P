package com.example.eventplanner;

import android.os.Bundle;
import android.view.*;
import androidx.annotation.*;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.*;
import com.google.android.material.snackbar.Snackbar;

public class EventListFragment extends Fragment {
    private EventViewModel viewModel;
    private EventAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_event_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(EventViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.recycler_events);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new EventAdapter(new EventAdapter.OnEventClickListener() {
            @Override
            public void onEditClick(Event event) {
                Bundle args = new Bundle();
                args.putInt("eventId", event.getId());
                Navigation.findNavController(view)
                        .navigate(R.id.action_eventListFragment_to_addEditEventFragment, args);
            }

            @Override
            public void onDeleteClick(Event event) {
                viewModel.delete(event);
                Snackbar.make(view, "\"" + event.getTitle() + "\" deleted", Snackbar.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(adapter);

        viewModel.getUpcomingEvents().observe(getViewLifecycleOwner(), events -> {
            adapter.submitList(events);
            View emptyState = view.findViewById(R.id.empty_state);
            emptyState.setVisibility(events == null || events.isEmpty() ? View.VISIBLE : View.GONE);
            recyclerView.setVisibility(events == null || events.isEmpty() ? View.GONE : View.VISIBLE);
        });
    }
}