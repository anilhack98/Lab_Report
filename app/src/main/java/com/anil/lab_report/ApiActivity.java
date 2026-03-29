package com.anil.lab_report;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiActivity extends AppCompatActivity {

    private TextView tvApiResult;
    private EditText etName, etEmail;
    private JsonPlaceholderApi jsonPlaceholderApi;
    // Local list to keep track of added users during the session
    private final List<Post> localUserList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_api);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("API Client-Server");
        }

        tvApiResult = findViewById(R.id.tvApiResult);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        Button btnViewAll = findViewById(R.id.btnGetPosts);
        Button btnAdd = findViewById(R.id.btnPostData);

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        jsonPlaceholderApi = retrofit.create(JsonPlaceholderApi.class);

        btnViewAll.setOnClickListener(v -> getUsers());
        btnAdd.setOnClickListener(v -> createUser());
    }

    private void getUsers() {
        tvApiResult.setText("Loading users...");
        Call<List<Post>> call = jsonPlaceholderApi.getUsers();

        call.enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (!response.isSuccessful()) {
                    tvApiResult.setText("Code: " + response.code());
                    return;
                }

                List<Post> serverUsers = response.body();
                StringBuilder content = new StringBuilder();
                
                // Show Locally Added Users first
                content.append("--- Locally Added Users ---\n");
                if (localUserList.isEmpty()) {
                    content.append("(No users added yet)\n");
                } else {
                    for (Post user : localUserList) {
                        content.append("ID: ").append(user.getId()).append(" (Local)\n")
                                .append("Name: ").append(user.getName()).append("\n")
                                .append("Email: ").append(user.getEmail()).append("\n\n");
                    }
                }

                // Show Server Users
                content.append("\n--- Server Users (Fake API) ---\n");
                if (serverUsers != null) {
                    for (Post user : serverUsers) {
                        content.append("ID: ").append(user.getId()).append("\n")
                                .append("Name: ").append(user.getName()).append("\n")
                                .append("Email: ").append(user.getEmail()).append("\n\n");
                        // Limit to 3 for clarity
                        if (user.getId() != null && user.getId() >= 3) break;
                    }
                }
                tvApiResult.setText(content.toString());
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                tvApiResult.setText("Error: " + t.getMessage());
            }
        });
    }

    private void createUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please enter both name and email", Toast.LENGTH_SHORT).show();
            return;
        }

        Post user = new Post(name, email);
        tvApiResult.setText("Adding user...");

        Call<Post> call = jsonPlaceholderApi.createUser(user);
        call.enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (!response.isSuccessful()) {
                    tvApiResult.setText("Code: " + response.code());
                    return;
                }

                Post userResponse = response.body();
                if (userResponse != null) {
                    // JSONPlaceholder always returns ID 11 for new users. 
                    // To distinguish them in View All, let's add it to our local list.
                    localUserList.add(userResponse);
                    
                    String content = "POST Successful (User Added Simulation)!\n\n" +
                            "Status Code: " + response.code() + "\n" +
                            "ID: " + userResponse.getId() + "\n" +
                            "Name: " + userResponse.getName() + "\n" +
                            "Email: " + userResponse.getEmail() + "\n\n" +
                            "Note: Fake API doesn't save to DB. Added to local list for display.";
                    tvApiResult.setText(content);
                }
                
                etName.setText("");
                etEmail.setText("");
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                tvApiResult.setText("Error: " + t.getMessage());
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
