# Keep Room entities & constructors
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# Keep kotlinx.serialization serializers
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.matchmaker.shared.domain.model.**$$serializer { *; }
-keepclassmembers class com.matchmaker.shared.domain.model.** {
    *** Companion;
}
-keepclasseswithmembers class com.matchmaker.shared.domain.model.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# OkHttp / Coil
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**
-dontwarn org.bouncycastle.**
