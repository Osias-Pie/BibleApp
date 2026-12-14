# Room keep rules
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# Gson & Importation Entities keep rules
-keepclassmembers class * {
    @com.google.gson.annotations.SerializedName <fields>;
}
-keep class com.isgg.bibleapp.data.local.importation.** { *; }
-keepclassmembers class com.isgg.bibleapp.data.local.importation.** { *; }
-keep class com.isgg.bibleapp.data.local.entity.** { *; }
-keepclassmembers class com.isgg.bibleapp.data.local.entity.** { *; }

# Jetpack Compose keep rules
-keep class androidx.compose.material3.** { *; }
