package com.example.to_do_list;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TasksActivity extends AppCompatActivity implements TaskAdapter.TaskActionListener {

    private static final int MAX_TITLE_LENGTH = 25;
    private static final int MAX_API_TASKS = 10;

    private DrawerLayout drawerLayout;
    private TabLayout tabLayout;
    private RecyclerView recyclerView;
    private TextView tvEmpty;
    private TaskAdapter adapter;
    private final List<Task> displayedTasks = new ArrayList<>();
    private int sampleCounter = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasks);

        drawerLayout = findViewById(R.id.drawer_layout);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        tabLayout = findViewById(R.id.tab_layout);
        recyclerView = findViewById(R.id.recycler_tasks);
        tvEmpty = findViewById(R.id.tv_empty);
        NavigationView navView = findViewById(R.id.nav_view);

        // ---------- Options menu (3 dots on toolbar) ----------
        toolbar.inflateMenu(R.menu.menu_options);
        toolbar.setOnMenuItemClickListener(this::onOptionsItemClicked);
        if (toolbar.getOverflowIcon() != null) {
            toolbar.getOverflowIcon().setTint(Color.WHITE);
        }

        // ---------- Navigation Drawer ----------
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar, android.R.string.ok, android.R.string.cancel);
        toggle.getDrawerArrowDrawable().setColor(Color.WHITE);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        navView.setCheckedItem(R.id.nav_all_tasks);
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_all_tasks) {
                selectTab(0);
            } else if (id == R.id.nav_pending) {
                selectTab(1);
            } else if (id == R.id.nav_completed) {
                selectTab(2);
            } else if (id == R.id.nav_dashboard) {
                startActivity(new Intent(this, DashboardActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_logout) {
                Intent i = new Intent(this, LoginActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(i);
                finish();
            }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // ---------- Adapter + RecyclerView ----------
        adapter = new TaskAdapter(displayedTasks, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // ---------- Context menu (long press on a row) ----------
        registerForContextMenu(recyclerView);

        // ---------- Tabs ----------
        tabLayout.addTab(tabLayout.newTab().setText("All"));
        tabLayout.addTab(tabLayout.newTab().setText("Pending"));
        tabLayout.addTab(tabLayout.newTab().setText("Completed"));
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                loadTasks();
                int[] ids = {R.id.nav_all_tasks, R.id.nav_pending, R.id.nav_completed};
                navView.setCheckedItem(ids[tab.getPosition()]);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });

        loadTasks();
    }

    private void selectTab(int index) {
        TabLayout.Tab tab = tabLayout.getTabAt(index);
        if (tab != null) {
            tab.select();
        }
    }

    // ---------- Data source -> adapter ----------
    private void loadTasks() {
        int position = tabLayout.getSelectedTabPosition();
        List<Task> data;
        if (position == 1) {
            data = TaskRepository.getByStatus(false);
        } else if (position == 2) {
            data = TaskRepository.getByStatus(true);
        } else {
            data = TaskRepository.getAll();
        }
        displayedTasks.clear();
        displayedTasks.addAll(data);
        adapter.notifyDataSetChanged();
        tvEmpty.setVisibility(displayedTasks.isEmpty() ? View.VISIBLE : View.GONE);
    }

    // ---------- Options menu actions ----------
    private boolean onOptionsItemClicked(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add_task) {
            TaskRepository.add("New task " + sampleCounter++, "Added from options menu", false);
            loadTasks();
            Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_clear_completed) {
            TaskRepository.deleteCompleted();
            loadTasks();
            Toast.makeText(this, "Completed tasks cleared", Toast.LENGTH_SHORT).show();
            return true;
        } else if (id == R.id.action_fetch_api) {
            fetchTasksFromApi();
            return true;
        } else if (id == R.id.action_about) {
            new AlertDialog.Builder(this)
                    .setTitle("About")
                    .setMessage("To-Do List App\nAssignment 3 - Mobile Application Development")
                    .setPositiveButton("OK", null)
                    .show();
            return true;
        }
        return false;
    }

    // ---------- API call (Retrofit) ----------
    private void fetchTasksFromApi() {
        Toast.makeText(this, "Fetching tasks from API...", Toast.LENGTH_SHORT).show();

        ApiService api = RetrofitClient.getApiService();
        api.getTodos().enqueue(new Callback<TodoResponse>() {
            @Override
            public void onResponse(Call<TodoResponse> call, Response<TodoResponse> response) {
                if (response.isSuccessful() && response.body() != null
                        && response.body().getTodos() != null) {
                    List<TodoItem> items = response.body().getTodos();
                    int added = 0;
                    for (TodoItem item : items) {
                        if (added >= MAX_API_TASKS) {
                            break;
                        }
                        String title = item.getTitle();
                        // Only take tasks whose full name is already short
                        if (title == null || title.length() > MAX_TITLE_LENGTH) {
                            continue;
                        }
                        boolean exists = false;
                        for (Task t : TaskRepository.getAll()) {
                            if (title.equals(t.getTitle())) {
                                exists = true;
                                break;
                            }
                        }
                        if (!exists) {
                            TaskRepository.add(title, "Loaded from API", item.isCompleted());
                            added++;
                        }
                    }
                    loadTasks();
                    Toast.makeText(TasksActivity.this,
                            added + " tasks loaded from API", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(TasksActivity.this,
                            "Server error: " + response.code(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<TodoResponse> call, Throwable t) {
                Toast.makeText(TasksActivity.this,
                        "API failed: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    // ---------- Context menu ----------
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        Task task = adapter.getLongPressedTask();
        if (task != null) {
            menu.setHeaderTitle(task.getTitle());
        }
        getMenuInflater().inflate(R.menu.menu_task_item, menu);
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {
        Task task = adapter.getLongPressedTask();
        if (task == null) {
            return super.onContextItemSelected(item);
        }
        int id = item.getItemId();
        if (id == R.id.action_toggle) {
            onToggle(task);
            return true;
        } else if (id == R.id.action_edit) {
            onEdit(task);
            return true;
        } else if (id == R.id.action_delete) {
            onDelete(task);
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // ---------- Actions shared by popup menu and context menu ----------
    @Override
    public void onToggle(Task task) {
        task.setCompleted(!task.isCompleted());
        loadTasks();
    }

    @Override
    public void onDelete(Task task) {
        TaskRepository.delete(task);
        loadTasks();
        Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onEdit(Task task) {
        EditText input = new EditText(this);
        input.setText(task.getTitle());
        input.setSelection(input.getText().length());
        input.setPadding(48, 32, 48, 32);

        new AlertDialog.Builder(this)
                .setTitle("Edit task")
                .setView(input)
                .setPositiveButton("Save", (dialog, which) -> {
                    String newTitle = input.getText().toString().trim();
                    if (!newTitle.isEmpty()) {
                        task.setTitle(newTitle);
                        loadTasks();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}