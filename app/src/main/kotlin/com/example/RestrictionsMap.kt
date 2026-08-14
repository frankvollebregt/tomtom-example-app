package com.example

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import com.tomtom.quantity.Weight.Companion.kilograms
import com.tomtom.sdk.init.TomTomSdk
import com.tomtom.sdk.location.GeoPoint
import com.tomtom.sdk.map.display.camera.InitialCameraOptions
import com.tomtom.sdk.map.display.compose.TomTomMap
import com.tomtom.sdk.map.display.compose.model.MapDisplayInfrastructure
import com.tomtom.sdk.map.display.compose.state.rememberMapViewState
import com.tomtom.sdk.map.display.style.StandardStyles
import com.tomtom.sdk.vehicle.Vehicle
import com.tomtom.sdk.vehicle.VehicleDimensions

@SuppressLint("RestrictedApi")
@Composable
fun RestrictionsMap() {
    // Try different parameters and observe the behavior
    val currentZoom = 12.0
    val currentVehicle = Vehicle.Truck(
        dimensions = VehicleDimensions(weight = 3501.kilograms)
    )

    val mapViewState = rememberMapViewState(
        initialCameraOptions = InitialCameraOptions.LocationBased(
            position = GeoPoint(latitude=51.82, longitude=4.94),
            zoom = currentZoom
        ),
        initialStyle = StandardStyles.TomTomMaps.VEHICLE_RESTRICTIONS,
    ) {
        this.styleState.showVehicleRestrictions = true
    }

    TomTomMap(
        infrastructure = MapDisplayInfrastructure(TomTomSdk.sdkContext) {
            vehicle = currentVehicle
        },
        state = mapViewState,
    )
}

