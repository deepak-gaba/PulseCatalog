# Retrofit, OkHttp, kotlinx.serialization, Room, Hilt and Coil ship their own consumer rules.
# Keep DTO serializers reachable for reflective lookup by the Retrofit converter.
-keepclassmembers @kotlinx.serialization.Serializable class com.pulsecatalog.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}
