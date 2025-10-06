package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgyr {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb;
    private static final zzgzg zzc;
    private static final zzgzg zzd;

    static {
        Class<?> cls;
        Class<?> cls2;
        zzgzg zzgzgVar = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zzb = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                zzgzgVar = (zzgzg) cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (Throwable unused3) {
            }
        }
        zzc = zzgzgVar;
        zzd = new zzgzi();
    }

    public static void zzA(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzu(i2, list, z);
    }

    public static void zzB(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzx(i2, list, z);
    }

    public static void zzC(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzz(i2, list, z);
    }

    public static void zzD(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzB(i2, list, z);
    }

    public static void zzE(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzD(i2, list, z);
    }

    public static void zzF(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzI(i2, list, z);
    }

    public static void zzG(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzK(i2, list, z);
    }

    static int zza(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgwn) {
            zzgwn zzgwnVar = (zzgwn) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzx(zzgwnVar.zze(i3));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzx(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    static int zzb(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgvt.zzA(i2 << 3) + 4);
    }

    static int zzc(List list) {
        return list.size() * 4;
    }

    static int zzd(int i2, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzgvt.zzA(i2 << 3) + 8);
    }

    static int zze(List list) {
        return list.size() * 8;
    }

    static int zzf(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgwn) {
            zzgwn zzgwnVar = (zzgwn) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzx(zzgwnVar.zze(i3));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzx(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    static int zzg(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgxl) {
            zzgxl zzgxlVar = (zzgxl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzB(zzgxlVar.zze(i3));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzB(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return i2;
    }

    static int zzh(int i2, Object obj, zzgyp zzgypVar) {
        int i3 = i2 << 3;
        if (!(obj instanceof zzgxc)) {
            return zzgvt.zzA(i3) + zzgvt.zzy((zzgxw) obj, zzgypVar);
        }
        int i4 = zzgvt.zzf;
        int zza2 = ((zzgxc) obj).zza();
        return zzgvt.zzA(i3) + zzgvt.zzA(zza2) + zza2;
    }

    static int zzi(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgwn) {
            zzgwn zzgwnVar = (zzgwn) list;
            i2 = 0;
            while (i3 < size) {
                int zze = zzgwnVar.zze(i3);
                i2 += zzgvt.zzA((zze >> 31) ^ (zze + zze));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                int intValue = ((Integer) list.get(i3)).intValue();
                i2 += zzgvt.zzA((intValue >> 31) ^ (intValue + intValue));
                i3++;
            }
        }
        return i2;
    }

    static int zzj(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgxl) {
            zzgxl zzgxlVar = (zzgxl) list;
            i2 = 0;
            while (i3 < size) {
                long zze = zzgxlVar.zze(i3);
                i2 += zzgvt.zzB((zze >> 63) ^ (zze + zze));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                long longValue = ((Long) list.get(i3)).longValue();
                i2 += zzgvt.zzB((longValue >> 63) ^ (longValue + longValue));
                i3++;
            }
        }
        return i2;
    }

    static int zzk(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgwn) {
            zzgwn zzgwnVar = (zzgwn) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzA(zzgwnVar.zze(i3));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzA(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    static int zzl(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzgxl) {
            zzgxl zzgxlVar = (zzgxl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzB(zzgxlVar.zze(i3));
                i3++;
            }
        } else {
            i2 = 0;
            while (i3 < size) {
                i2 += zzgvt.zzB(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static zzgzg zzm() {
        return zzc;
    }

    public static zzgzg zzn() {
        return zzd;
    }

    static Object zzo(Object obj, int i2, List list, zzgwq zzgwqVar, Object obj2, zzgzg zzgzgVar) {
        if (zzgwqVar == null) {
            return obj2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                int intValue = ((Integer) list.get(i4)).intValue();
                if (zzgwqVar.zza(intValue)) {
                    if (i4 != i3) {
                        list.set(i3, Integer.valueOf(intValue));
                    }
                    i3++;
                } else {
                    obj2 = zzp(obj, i2, intValue, obj2, zzgzgVar);
                }
            }
            if (i3 != size) {
                list.subList(i3, size).clear();
                return obj2;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = ((Integer) it.next()).intValue();
                if (!zzgwqVar.zza(intValue2)) {
                    obj2 = zzp(obj, i2, intValue2, obj2, zzgzgVar);
                    it.remove();
                }
            }
        }
        return obj2;
    }

    static Object zzp(Object obj, int i2, int i3, Object obj2, zzgzg zzgzgVar) {
        if (obj2 == null) {
            obj2 = zzgzgVar.zzc(obj);
        }
        zzgzgVar.zzl(obj2, i2, i3);
        return obj2;
    }

    static void zzq(zzgzg zzgzgVar, Object obj, Object obj2) {
        zzgzgVar.zzo(obj, zzgzgVar.zze(zzgzgVar.zzd(obj), zzgzgVar.zzd(obj2)));
    }

    public static void zzr(Class cls) {
        Class cls2;
        if (!zzgwm.class.isAssignableFrom(cls) && (cls2 = zzb) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzs(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zzt(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzc(i2, list, z);
    }

    public static void zzu(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzg(i2, list, z);
    }

    public static void zzv(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzj(i2, list, z);
    }

    public static void zzw(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzl(i2, list, z);
    }

    public static void zzx(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzn(i2, list, z);
    }

    public static void zzy(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzp(i2, list, z);
    }

    public static void zzz(int i2, List list, zzgvu zzgvuVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzgvuVar.zzs(i2, list, z);
    }
}
