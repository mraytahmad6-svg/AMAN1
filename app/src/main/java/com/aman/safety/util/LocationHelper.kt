package com.aman.safety.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import androidx.core.content.ContextCompat
import com.aman.safety.model.LocationPoint
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import java.util.Locale

object LocationHelper {

    fun hasLocationPermission(context: Context): Boolean {
        val fineGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val coarseGranted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return fineGranted || coarseGranted
    }

    fun isLocationEnabled(context: Context): Boolean {
        val manager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            ?: return false
        return manager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
            manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
    }

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation(
        context: Context,
        onSuccess: (LocationPoint) -> Unit,
        onError: (String) -> Unit
    ) {
        if (!hasLocationPermission(context)) {
            onError("لم يتم منح إذن الوصول إلى الموقع الجغرافي.")
            return
        }

        if (!isLocationEnabled(context)) {
            onError("خدمة الموقع (GPS) متوقفة على الهاتف. يرجى تفعيلها ثم المحاولة مجدداً.")
            return
        }

        val fusedClient = LocationServices.getFusedLocationProviderClient(context)
        val cancellationToken = CancellationTokenSource()

        fusedClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cancellationToken.token)
            .addOnSuccessListener { location: Location? ->
                if (location != null) {
                    onSuccess(location.toLocationPoint())
                } else {
                    fusedClient.lastLocation
                        .addOnSuccessListener { lastLoc: Location? ->
                            if (lastLoc != null) {
                                onSuccess(lastLoc.toLocationPoint())
                            } else {
                                onError("تعذّر تحديد الموقع بدقة حالياً. تأكدي من تفعيل GPS في مكان مفتوح.")
                            }
                        }
                        .addOnFailureListener {
                            onError("تعذّر الحصول على الموقع الحالي. يرجى المحاولة مرة أخرى.")
                        }
                }
            }
            .addOnFailureListener {
                fusedClient.lastLocation
                    .addOnSuccessListener { lastLoc: Location? ->
                        if (lastLoc != null) {
                            onSuccess(lastLoc.toLocationPoint())
                        } else {
                            onError("حدث خطأ أثناء قراءة الموقع الجغرافي.")
                        }
                    }
                    .addOnFailureListener {
                        onError("حدث خطأ أثناء قراءة الموقع الجغرافي.")
                    }
            }
    }

    private fun Location.toLocationPoint(): LocationPoint {
        val latStr = String.format(Locale.US, "%.6f", latitude)
        val lngStr = String.format(Locale.US, "%.6f", longitude)
        return LocationPoint(
            latitude = latitude,
            longitude = longitude,
            accuracyMeters = accuracy,
            mapsUrl = "https://maps.google.com/?q=$latStr,$lngStr"
        )
    }
}
