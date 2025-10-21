package com.example.addfragmentsa;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.firestore.FirebaseFirestore;


public class WatchesFragment extends Fragment {
    private EditText etPrice, etSize, etColor, etGender;
    private Button btnSubmit;

    public FirebaseFirestore db;

    public WatchesFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_watches, container, false);


        return view;
    }

    @Override
    public void onStart() {
        super.onStart();

        etPrice = getActivity().findViewById(R.id.et_price);
        etSize = getActivity().findViewById(R.id.et_size);
        etColor = getActivity().findViewById(R.id.et_color);
        etGender = getActivity().findViewById(R.id.et_gender);
        btnSubmit = getActivity().findViewById(R.id.btn_submit);

        db = FirebaseFirestore.getInstance();

        btnSubmit.setOnClickListener(v -> saveWatchesToFirestore());
    }

    public void saveWatchesToFirestore() {
        String price = etPrice.getText().toString().trim();
        String size = etSize.getText().toString().trim();
        String color = etColor.getText().toString().trim();
        String gender = etGender.getText().toString().trim();

        if (price.isEmpty() || size.isEmpty() || color.isEmpty() || gender.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Watch watch = new Watch(price, size, color, gender);

        db.collection("watches")
                .add(watch)
                .addOnSuccessListener(documentReference ->
                        Toast.makeText(getActivity(), "Watch added!", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(getActivity(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}



