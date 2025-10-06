package com.google.android.gms.internal.ads;

import java.util.PriorityQueue;
import javax.annotation.ParametersAreNonnullByDefault;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
@ParametersAreNonnullByDefault
/* loaded from: classes2.dex */
public final class zzawz {
    static long zza(long j2, int i2) {
        if (i2 == 1) {
            return j2;
        }
        int i3 = i2 >> 1;
        long j3 = (j2 * j2) % 1073807359;
        return ((i2 & 1) == 0 ? zza(j3, i3) : j2 * (zza(j3, i3) % 1073807359)) % 1073807359;
    }

    static String zzb(String[] strArr, int i2, int i3) {
        int i4 = i3 + i2;
        if (strArr.length < i4) {
            zzcbn.zzg("Unable to construct shingle");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i5 = i4 - 1;
            if (i2 >= i5) {
                sb.append(strArr[i5]);
                return sb.toString();
            }
            sb.append(strArr[i2]);
            sb.append(' ');
            i2++;
        }
    }

    public static void zzc(String[] strArr, int i2, int i3, PriorityQueue priorityQueue) {
        int length = strArr.length;
        if (length < 6) {
            zzd(i2, zze(strArr, 0, length), zzb(strArr, 0, length), length, priorityQueue);
            return;
        }
        long zze = zze(strArr, 0, 6);
        zzd(i2, zze, zzb(strArr, 0, 6), 6, priorityQueue);
        int i4 = 1;
        while (true) {
            int length2 = strArr.length;
            if (i4 >= length2 - 5) {
                return;
            }
            long zza = zzawv.zza(strArr[i4 - 1]);
            long zza2 = zzawv.zza(strArr[i4 + 5]);
            String zzb = zzb(strArr, i4, 6);
            zze = ((((((zze + 1073807359) - ((zza(16785407L, 5) * ((zza + 2147483647L) % 1073807359)) % 1073807359)) % 1073807359) * 16785407) % 1073807359) + ((zza2 + 2147483647L) % 1073807359)) % 1073807359;
            zzd(i2, zze, zzb, length2, priorityQueue);
            i4++;
        }
    }

    static void zzd(int i2, long j2, String str, int i3, PriorityQueue priorityQueue) {
        zzawy zzawyVar = new zzawy(j2, str, i3);
        if ((priorityQueue.size() != i2 || (((zzawy) priorityQueue.peek()).zzc <= zzawyVar.zzc && ((zzawy) priorityQueue.peek()).zza <= zzawyVar.zza)) && !priorityQueue.contains(zzawyVar)) {
            priorityQueue.add(zzawyVar);
            if (priorityQueue.size() > i2) {
                priorityQueue.poll();
            }
        }
    }

    private static long zze(String[] strArr, int i2, int i3) {
        long zza = (zzawv.zza(strArr[0]) + 2147483647L) % 1073807359;
        for (int i4 = 1; i4 < i3; i4++) {
            zza = (((zza * 16785407) % 1073807359) + ((zzawv.zza(strArr[i4]) + 2147483647L) % 1073807359)) % 1073807359;
        }
        return zza;
    }
}
