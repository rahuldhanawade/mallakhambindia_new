# Keep line data for crash reports and retrace mappings, while hiding original file names.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Gson reads response DTO fields and their SerializedName annotations reflectively.
-keepattributes Signature,RuntimeVisibleAnnotations,RuntimeInvisibleAnnotations,AnnotationDefault
-keepclassmembers class ** {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Retrofit builds service calls from runtime method and parameter annotations.
-keepattributes RuntimeVisibleParameterAnnotations,RuntimeInvisibleParameterAnnotations
-keepclasseswithmembers,allowshrinking,allowobfuscation interface * {
    @retrofit2.http.* <methods>;
}

# Do not add broad -dontwarn or package-wide keep rules here. Android, Hilt,
# Compose, Retrofit, OkHttp, and Gson publish their own R8 consumer rules.
