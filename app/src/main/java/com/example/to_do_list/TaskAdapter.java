package com.example.to_do_list;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    public interface TaskActionListener {
        void onToggle(Task task);
        void onEdit(Task task);
        void onDelete(Task task);
    }

    private final List<Task> taskList;
    private final TaskActionListener listener;
    private int longPressedPosition = -1;

    public TaskAdapter(List<Task> taskList, TaskActionListener listener) {
        this.taskList = taskList;
        this.listener = listener;
    }

    public Task getLongPressedTask() {
        if (longPressedPosition >= 0 && longPressedPosition < taskList.size()) {
            return taskList.get(longPressedPosition);
        }
        return null;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvDescription.setText(task.getDescription());
        holder.tvStatus.setText(task.isCompleted() ? "COMPLETED" : "PENDING");

        // Long press on the row -> context menu (handled in the Activity)
        holder.itemView.setOnLongClickListener(v -> {
            longPressedPosition = holder.getAdapterPosition();
            return false;
        });

        // Click on the 3 dots -> popup menu
        holder.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.menu_task_item, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.action_toggle) {
                    listener.onToggle(task);
                    return true;
                } else if (id == R.id.action_edit) {
                    listener.onEdit(task);
                    return true;
                } else if (id == R.id.action_delete) {
                    listener.onDelete(task);
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvStatus;
        ImageButton btnMore;

        TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvStatus = itemView.findViewById(R.id.tv_status);
            btnMore = itemView.findViewById(R.id.btn_more);
        }
    }
}