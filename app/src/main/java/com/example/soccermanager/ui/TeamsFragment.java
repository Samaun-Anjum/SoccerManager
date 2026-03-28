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
import com.example.soccermanager.adapter.TeamAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.data.TeamRepository;
import com.example.soccermanager.iterator.TeamIterator;
import com.example.soccermanager.model.Team;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamsFragment extends Fragment {

    private TeamRepository repository;
    private TeamAdapter adapter;

    public TeamsFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewTeams);
        EditText search = view.findViewById(R.id.searchTeams);
        Button sortButton = view.findViewById(R.id.btnSortTeams);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        repository = new TeamRepository();
        for (Team team : DataProvider.createSampleTeams()) {
            repository.add(team);
        }

        List<Team> iteratedList = new ArrayList<>();
        TeamIterator iterator = new TeamIterator(repository.getAll());
        while (iterator.hasNext()) {
            iteratedList.add(iterator.next());
        }

        adapter = new TeamAdapter(iteratedList);
        recyclerView.setAdapter(adapter);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();

                List<Team> filtered = repository.filter(team ->
                        team.getName().toLowerCase().contains(query) ||
                                team.getCountry().toLowerCase().contains(query) ||
                                team.getLeague().toLowerCase().contains(query));

                adapter.updateList(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        sortButton.setOnClickListener(v -> {
            List<Team> sorted = repository.getAll();
            sorted.sort(Comparator.comparing(Team::getName));
            adapter.updateList(sorted);
        });
    }
}