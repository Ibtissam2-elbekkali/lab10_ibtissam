package com.example.lab10_ibtissam;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import android.widget.ArrayAdapter;

public class FragmentIbtissamList extends ListFragment {
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);

        String[] items = {
            "Ibtissam Item 1", "Ibtissam Item 2", "Ibtissam Item 3", "Ibtissam Item 4",
            "Ibtissam Item 5", "Ibtissam Item 6", "Ibtissam Item 7", "Ibtissam Item 8",
            "Ibtissam Item 9", "Ibtissam Item 10"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireActivity(),
                android.R.layout.simple_list_item_1,
                items
        );
        setListAdapter(adapter);
    }
}