package com.example.hospitrack;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.example.hospitrack.databinding.ActivityMapsBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

public class MapsActivity extends FragmentActivity {
    SupportMapFragment supportMapFragment;
    FusedLocationProviderClient client;
    double currentLat = 0, currentLong = 0;

    private ActivityMapsBinding binding;
    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMapsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        supportMapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);

        client = LocationServices.getFusedLocationProviderClient(this);
        String[] placeTypeList = {"hospital"};

        if (ActivityCompat.checkSelfPermission(MapsActivity.this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            getCurrentLocation();
        } else {
            ActivityCompat.requestPermissions(MapsActivity.this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 44);
        }

    }

    private void getCurrentLocation() {
        Task<Location> task = client.getLastLocation();
        task.addOnSuccessListener(new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    currentLat = location.getLatitude();
                    currentLong = location.getLongitude();
                    supportMapFragment.getMapAsync(new OnMapReadyCallback() {
                        @Override
                        public void onMapReady(@NonNull GoogleMap googleMap) {
                            LatLng latLng = new LatLng(14.586181499059927, 121.04153036101306);
                            Marker user = googleMap.addMarker(new MarkerOptions().position(latLng).title("Your Location").icon(BitmapDescriptorFactory.fromResource(R.drawable.user)));
                            user.showInfoWindow();
                            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng, 13));

                            LatLng mcmc = new LatLng(14.576297,121.035426);
                            googleMap.addMarker(new MarkerOptions().position(mcmc).title("Mandaluyong City Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng csmc = new LatLng(14.597256, 121.045985);
                            googleMap.addMarker(new MarkerOptions().position(csmc).title("Cardinal Santos Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng tmc = new LatLng(14.589899, 121.069035);
                            googleMap.addMarker(new MarkerOptions().position(tmc).title("The Medical City").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng sjmc = new LatLng(14.606523, 121.023509);
                            googleMap.addMarker(new MarkerOptions().position(sjmc).title("San Juan Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng uerm = new LatLng(14.606554, 121.020741);
                            googleMap.addMarker(new MarkerOptions().position(uerm).title("University of the East Ramon Magsaysay").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng smpch = new LatLng(14.598880, 121.031591);
                            googleMap.addMarker(new MarkerOptions().position(smpch).title("Saint Martin de Porres Charity Hospital").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng mmc = new LatLng(14.559303, 121.014810);
                            googleMap.addMarker(new MarkerOptions().position(mmc).title("Makati Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng vrpmc = new LatLng(14.576977, 121.050028);
                            googleMap.addMarker(new MarkerOptions().position(vrpmc).title("VRP Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            LatLng rmc = new LatLng(14.563898, 121.066132);
                            googleMap.addMarker(new MarkerOptions().position(rmc).title("Rizal Medical Center").icon(BitmapDescriptorFactory.fromResource(R.drawable.hospital)));

                            googleMap.setOnMarkerClickListener(new GoogleMap.OnMarkerClickListener() {
                                @Override
                                public boolean onMarkerClick(@NonNull Marker marker) {
                                    String markertitle = marker.getTitle();

                                    Intent i = new Intent(MapsActivity.this, InfoActivity.class);
                                    i.putExtra("title", markertitle);
                                    startActivity(i);

                                    return false;
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode == 44) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            }
        }
    }
}