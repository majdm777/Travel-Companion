# proguard-rules.pro
# Add project specific ProGuard rules here.

# Keep Room entities
-keep class com.travelcompanion.database.entities.** { *; }

# Keep Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
 <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}

# Keep Volley
-keep class com.android.volley.** { *; }
