# Keep Glide classes

#-keep public class * implements com.bumptech.glide.module.GlideModule
#-keep public enum com.bumptech.glide.load.resource.bitmap.ImageHeaderParser$** {
#    **[] $VALUES;
#    public *;
#}

# Retrofit / Gson
-keep class com.google.gson.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn com.squareup.okhttp.**
-dontwarn okio.**

# Lottie
-keep class com.airbnb.lottie.** { *; }
