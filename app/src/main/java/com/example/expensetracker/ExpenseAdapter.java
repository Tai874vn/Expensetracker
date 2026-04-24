package com.example.expensetracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> itemList;
    private ItemClickHandler clickHandler;

    public interface ItemClickHandler {
        void onExpenseClick(Expense expense, int itemIndex);
    }

    public ExpenseAdapter(List<Expense> itemList, ItemClickHandler clickHandler) {
        this.itemList     = itemList;
        this.clickHandler = clickHandler;
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, final int position) {
        final Expense currentItem = itemList.get(position);
        holder.nameView.setText(currentItem.getName());
        holder.costView.setText("$" + currentItem.getAmount());
        holder.dateView.setText(currentItem.getDate());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (clickHandler != null) {
                    clickHandler.onExpenseClick(currentItem, position);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView nameView, costView, dateView;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            nameView = itemView.findViewById(R.id.tvExpenseName);
            costView = itemView.findViewById(R.id.tvExpenseAmount);
            dateView = itemView.findViewById(R.id.tvExpenseDate);
        }
    }
}