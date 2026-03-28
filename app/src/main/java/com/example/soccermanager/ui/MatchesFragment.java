package com.example.soccermanager.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccermanager.R;
import com.example.soccermanager.adapter.MatchAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.data.MatchRepository;
import com.example.soccermanager.model.Match;

import java.util.Comparator;
import java.util.List;

public class MatchesFragment extends Fragment {

    private MatchRepository repository;
    private MatchAdapter adapter;

    public MatchesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewMatches);
        EditText search = view.findViewById(R.id.searchMatches);
        Button sortButton = view.findViewById(R.id.btnSortMatches);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        repository = new MatchRepository();
        for (Match match : DataProvider.createSampleMatches()) {
            repository.add(match);
        }

        adapter = new MatchAdapter(repository.getAll());
        recyclerView.setAdapter(adapter);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();

                List<Match> filtered = repository.filter(match ->
                        match.getHomeTeam().toLowerCase().contains(query) ||
                                match.getAwayTeam().toLowerCase().contains(query));

                adapter.updateList(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        sortButton.setOnClickListener(v -> {
            List<Match> sorted = repository.getAll();
            sorted.sort(Comparator.comparing(Match::getName));
            adapter.updateList(sorted);
        });
    }
}