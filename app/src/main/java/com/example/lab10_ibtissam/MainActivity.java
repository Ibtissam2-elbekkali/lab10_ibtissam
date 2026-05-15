package com.example.lab10_ibtissam;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerIbtissam;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar_ibtissam);
        setSupportActionBar(toolbar);

        drawerIbtissam = findViewById(R.id.drawer_layout_ibtissam);
        NavigationView navigationView = findViewById(R.id.nav_view_ibtissam);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerIbtissam, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawerIbtissam.addDrawerListener(toggle);
        toggle.syncState();

        // Gestion du bouton flottant (FAB)
        FloatingActionButton fab = findViewById(R.id.fab_ibtissam);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Toast.makeText(MainActivity.this, "Action Ibtissam", Toast.LENGTH_SHORT).show();
            }
        });

        // Affichage du premier fragment par défaut
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu_ibtissam, new FragmentIbtissam1())
                    .commit();
            navigationView.setCheckedItem(R.id.nav_ibtissam_1);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        Fragment selectedFragment = null;
        int id = item.getItemId();

        if (id == R.id.nav_ibtissam_1) {
            selectedFragment = new FragmentIbtissam1();
        } else if (id == R.id.nav_ibtissam_2) {
            selectedFragment = new FragmentIbtissam2();
        } else if (id == R.id.nav_ibtissam_list) {
            selectedFragment = new FragmentIbtissamList();
        }

        if (selectedFragment != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.contenu_ibtissam, selectedFragment)
                    .commit();
        }

        drawerIbtissam.closeDrawer(GravityCompat.START);
        return true;
    }

    @Override
    public void onBackPressed() {
        if (drawerIbtissam.isDrawerOpen(GravityCompat.START)) {
            drawerIbtissam.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}
