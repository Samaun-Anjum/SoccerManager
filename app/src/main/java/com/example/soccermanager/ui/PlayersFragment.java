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
import com.example.soccermanager.adapter.PlayerAdapter;
import com.example.soccermanager.data.DataProvider;
import com.example.soccermanager.data.PlayerRepository;
import com.example.soccermanager.model.Player;

import java.util.Comparator;
import java.util.List;

public class PlayersFragment extends Fragment {

    private PlayerRepository repository;
    private PlayerAdapter adapter;

    public PlayersFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_players, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewPlayers);
        EditText search = view.findViewById(R.id.searchPlayers);
        Button sortButton = view.findViewById(R.id.btnSortPlayers);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        repository = new PlayerRepository();
        for (Player player : DataProvider.createSamplePlayers()) {
            repository.add(player);
        }

        adapter = new PlayerAdapter(repository.getAll());
        recyclerView.setAdapter(adapter);

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().toLowerCase().trim();

                List<Player> filtered = repository.filter(player ->
                        player.getName().toLowerCase().contains(query) ||
                                player.getPosition().toLowerCase().contains(query) ||
                                player.getTeam().toLowerCase().contains(query));

                adapter.updateList(filtered);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        sortButton.setOnClickListener(v -> {
            List<Player> sorted = repository.getAll();
            sorted.sort(Comparator.comparing(Player::getName));
            adapter.updateList(sorted);
        });
    }
}