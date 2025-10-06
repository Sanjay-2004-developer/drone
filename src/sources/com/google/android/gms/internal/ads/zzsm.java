package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzsm {
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i2, int i3, double d2) {
        List<MediaCodecInfo.VideoCapabilities.PerformancePoint> supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty() || zzfs.zzb.equals("sabrina") || zzfs.zzb.equals("boreal") || zzfs.zzd.startsWith("Lenovo TB-X605") || zzfs.zzd.startsWith("Lenovo TB-X606") || zzfs.zzd.startsWith("Lenovo TB-X616")) {
            return 0;
        }
        MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint = new MediaCodecInfo.VideoCapabilities.PerformancePoint(i2, i3, (int) d2);
        for (int i4 = 0; i4 < supportedPerformancePoints.size(); i4++) {
            if (supportedPerformancePoints.get(i4).covers(performancePoint)) {
                return 2;
            }
        }
        return 1;
    }
}
