package com.example.expensetracker;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements ExpenseAdapter.ItemClickHandler {

    private RecyclerView expenseRecycler;
    private ExpenseAdapter listAdapter;
    private List<Expense> entries;
    private FloatingActionButton addButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        entries         = new ArrayList<>();
        expenseRecycler = findViewById(R.id.recyclerView);
        addButton       = findViewById(R.id.fabAdd);

        listAdapter = new ExpenseAdapter(entries, this);
        expenseRecycler.setLayoutManager(new LinearLayoutManager(this));
        expenseRecycler.setAdapter(listAdapter);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openExpenseForm(null, -1);
            }
        });
    }

    private void openExpenseForm(final Expense selectedItem, final int itemIndex) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View formView = inflater.inflate(R.layout.dialog_expense, null);
        builder.setView(formView);

        final EditText nameInput   = formView.findViewById(R.id.etExpenseName);
        final EditText amountInput = formView.findViewById(R.id.etExpenseAmount);
        final EditText dateInput   = formView.findViewById(R.id.etExpenseDate);

        if (selectedItem != null) {
            builder.setTitle("Edit Expense");
            nameInput.setText(selectedItem.getName());
            amountInput.setText(String.valueOf(selectedItem.getAmount()));
            dateInput.setText(selectedItem.getDate());

            builder.setNeutralButton("Delete", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    entries.remove(itemIndex);
                    listAdapter.notifyDataSetChanged();
                }
            });
        } else {
            builder.setTitle("Add Expense");
        }

        dateInput.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Calendar cal = Calendar.getInstance();
                int yr  = cal.get(Calendar.YEAR);
                int mo  = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);

                DatePickerDialog picker = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int month, int dayOfMonth) {
                                String chosenDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                                dateInput.setText(chosenDate);
                            }
                        }, yr, mo, day);
                picker.show();
            }
        });

        String actionLabel = (selectedItem == null) ? "Add" : "Update";
        builder.setPositiveButton(actionLabel, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String entryName  = nameInput.getText().toString().trim();
                String rawAmount  = amountInput.getText().toString().trim();
                String entryDate  = dateInput.getText().toString().trim();

                if (entryName.isEmpty() || rawAmount.isEmpty() || entryDate.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please fill all fields",
                            Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        double parsedAmount = Double.parseDouble(rawAmount);
                        if (selectedItem == null) {
                            entries.add(new Expense(entryName, parsedAmount, entryDate));
                        } else {
                            selectedItem.setName(entryName);
                            selectedItem.setAmount(parsedAmount);
                            selectedItem.setDate(entryDate);
                        }
                        listAdapter.notifyDataSetChanged();
                    } catch (NumberFormatException e) {
                        Toast.makeText(MainActivity.this, "Invalid amount entered",
                                Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    @Override
    public void onExpenseClick(Expense expense, int itemIndex) {
        openExpenseForm(expense, itemIndex);
    }
}