
# TANU AI ProGuard Rules

# Keep application class
-keep class com.tanu.ai.TanuApplication { *; }

# Keep Room database annotations
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class * { *; }

# Keep Kotlin serialization and metadata
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes InnerClasses
-keepattributes EnclosingMethod

# Keep application model classes
-keep class com.tanu.ai.data.model.** { *; }

# Keep Retrofit/OkHttp related generic signatures
-keepattributes Exceptions
