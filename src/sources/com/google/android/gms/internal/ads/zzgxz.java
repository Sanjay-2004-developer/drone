package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgxz<T> implements zzgyp<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzgzq.zzi();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzgxw zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzgxk zzm;
    private final zzgzg zzn;
    private final zzgvz zzo;
    private final zzgyb zzp;
    private final zzgxr zzq;

    private zzgxz(int[] iArr, Object[] objArr, int i2, int i3, zzgxw zzgxwVar, int i4, boolean z, int[] iArr2, int i5, int i6, zzgyb zzgybVar, zzgxk zzgxkVar, zzgzg zzgzgVar, zzgvz zzgvzVar, zzgxr zzgxrVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = zzgxwVar instanceof zzgwm;
        boolean z2 = false;
        if (zzgvzVar != null && zzgvzVar.zzh(zzgxwVar)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i5;
        this.zzl = i6;
        this.zzp = zzgybVar;
        this.zzm = zzgxkVar;
        this.zzn = zzgzgVar;
        this.zzo = zzgvzVar;
        this.zzg = zzgxwVar;
        this.zzq = zzgxrVar;
    }

    private final Object zzA(Object obj, int i2) {
        zzgyp zzx = zzx(i2);
        int zzu = zzu(i2) & 1048575;
        if (!zzN(obj, i2)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private final Object zzB(Object obj, int i2, int i3) {
        zzgyp zzx = zzx(i3);
        if (!zzR(obj, i2, i3)) {
            return zzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i3) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object zze = zzx.zze();
        if (object != null) {
            zzx.zzg(zze, object);
        }
        return zze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzE(Object obj, Object obj2, int i2) {
        if (zzN(obj2, i2)) {
            int zzu = zzu(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = zzu;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i2] + " is present but null: " + obj2.toString());
            }
            zzgyp zzx = zzx(i2);
            if (!zzN(obj, i2)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j2, zze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzH(obj, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j2, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i2) {
        int i3 = this.zzc[i2];
        if (zzR(obj2, i3, i2)) {
            int zzu = zzu(i2) & 1048575;
            Unsafe unsafe = zzb;
            long j2 = zzu;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i2] + " is present but null: " + obj2.toString());
            }
            zzgyp zzx = zzx(i2);
            if (!zzR(obj, i3, i2)) {
                if (zzQ(object)) {
                    Object zze = zzx.zze();
                    zzx.zzg(zze, object);
                    unsafe.putObject(obj, j2, zze);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                zzI(obj, i3, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!zzQ(object2)) {
                Object zze2 = zzx.zze();
                zzx.zzg(zze2, object2);
                unsafe.putObject(obj, j2, zze2);
                object2 = zze2;
            }
            zzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i2, zzgyh zzgyhVar) throws IOException {
        long j2 = i2 & 1048575;
        if (zzM(i2)) {
            zzgzq.zzv(obj, j2, zzgyhVar.zzs());
        } else if (this.zzi) {
            zzgzq.zzv(obj, j2, zzgyhVar.zzr());
        } else {
            zzgzq.zzv(obj, j2, zzgyhVar.zzp());
        }
    }

    private final void zzH(Object obj, int i2) {
        int zzr = zzr(i2);
        long j2 = 1048575 & zzr;
        if (j2 == 1048575) {
            return;
        }
        zzgzq.zzt(obj, j2, (1 << (zzr >>> 20)) | zzgzq.zzd(obj, j2));
    }

    private final void zzI(Object obj, int i2, int i3) {
        zzgzq.zzt(obj, zzr(i3) & 1048575, i2);
    }

    private final void zzJ(Object obj, int i2, Object obj2) {
        zzb.putObject(obj, zzu(i2) & 1048575, obj2);
        zzH(obj, i2);
    }

    private final void zzK(Object obj, int i2, int i3, Object obj2) {
        zzb.putObject(obj, zzu(i3) & 1048575, obj2);
        zzI(obj, i2, i3);
    }

    private final boolean zzL(Object obj, Object obj2, int i2) {
        return zzN(obj, i2) == zzN(obj2, i2);
    }

    private static boolean zzM(int i2) {
        return (i2 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i2) {
        int zzr = zzr(i2);
        long j2 = zzr & 1048575;
        if (j2 != 1048575) {
            return (zzgzq.zzd(obj, j2) & (1 << (zzr >>> 20))) != 0;
        }
        int zzu = zzu(i2);
        long j3 = zzu & 1048575;
        switch (zzt(zzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzgzq.zzb(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzgzq.zzc(obj, j3)) != 0;
            case 2:
                return zzgzq.zzf(obj, j3) != 0;
            case 3:
                return zzgzq.zzf(obj, j3) != 0;
            case 4:
                return zzgzq.zzd(obj, j3) != 0;
            case 5:
                return zzgzq.zzf(obj, j3) != 0;
            case 6:
                return zzgzq.zzd(obj, j3) != 0;
            case 7:
                return zzgzq.zzz(obj, j3);
            case 8:
                Object zzh = zzgzq.zzh(obj, j3);
                if (zzh instanceof String) {
                    return !((String) zzh).isEmpty();
                }
                if (zzh instanceof zzgve) {
                    return !zzgve.zzb.equals(zzh);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzgzq.zzh(obj, j3) != null;
            case 10:
                return !zzgve.zzb.equals(zzgzq.zzh(obj, j3));
            case 11:
                return zzgzq.zzd(obj, j3) != 0;
            case 12:
                return zzgzq.zzd(obj, j3) != 0;
            case 13:
                return zzgzq.zzd(obj, j3) != 0;
            case 14:
                return zzgzq.zzf(obj, j3) != 0;
            case 15:
                return zzgzq.zzd(obj, j3) != 0;
            case 16:
                return zzgzq.zzf(obj, j3) != 0;
            case 17:
                return zzgzq.zzh(obj, j3) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? zzN(obj, i2) : (i4 & i5) != 0;
    }

    private static boolean zzP(Object obj, int i2, zzgyp zzgypVar) {
        return zzgypVar.zzk(zzgzq.zzh(obj, i2 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzgwm) {
            return ((zzgwm) obj).zzaY();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i2, int i3) {
        return zzgzq.zzd(obj, (long) (zzr(i3) & 1048575)) == i2;
    }

    private static boolean zzS(Object obj, long j2) {
        return ((Boolean) zzgzq.zzh(obj, j2)).booleanValue();
    }

    private static final void zzT(int i2, Object obj, zzgvu zzgvuVar) throws IOException {
        if (obj instanceof String) {
            zzgvuVar.zzF(i2, (String) obj);
        } else {
            zzgvuVar.zzd(i2, (zzgve) obj);
        }
    }

    static zzgzh zzd(Object obj) {
        zzgwm zzgwmVar = (zzgwm) obj;
        zzgzh zzgzhVar = zzgwmVar.zzc;
        if (zzgzhVar != zzgzh.zzc()) {
            return zzgzhVar;
        }
        zzgzh zzf = zzgzh.zzf();
        zzgwmVar.zzc = zzf;
        return zzf;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.ads.zzgxz zzl(java.lang.Class r33, com.google.android.gms.internal.ads.zzgxt r34, com.google.android.gms.internal.ads.zzgyb r35, com.google.android.gms.internal.ads.zzgxk r36, com.google.android.gms.internal.ads.zzgzg r37, com.google.android.gms.internal.ads.zzgvz r38, com.google.android.gms.internal.ads.zzgxr r39) {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgxz.zzl(java.lang.Class, com.google.android.gms.internal.ads.zzgxt, com.google.android.gms.internal.ads.zzgyb, com.google.android.gms.internal.ads.zzgxk, com.google.android.gms.internal.ads.zzgzg, com.google.android.gms.internal.ads.zzgvz, com.google.android.gms.internal.ads.zzgxr):com.google.android.gms.internal.ads.zzgxz");
    }

    private static double zzn(Object obj, long j2) {
        return ((Double) zzgzq.zzh(obj, j2)).doubleValue();
    }

    private static float zzo(Object obj, long j2) {
        return ((Float) zzgzq.zzh(obj, j2)).floatValue();
    }

    private static int zzp(Object obj, long j2) {
        return ((Integer) zzgzq.zzh(obj, j2)).intValue();
    }

    private final int zzq(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzs(i2, 0);
    }

    private final int zzr(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzs(int i2, int i3) {
        int length = (this.zzc.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = this.zzc[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    private static int zzt(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzu(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzv(Object obj, long j2) {
        return ((Long) zzgzq.zzh(obj, j2)).longValue();
    }

    private final zzgwq zzw(int i2) {
        int i3 = i2 / 3;
        return (zzgwq) this.zzd[i3 + i3 + 1];
    }

    private final zzgyp zzx(int i2) {
        Object[] objArr = this.zzd;
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzgyp zzgypVar = (zzgyp) objArr[i4];
        if (zzgypVar != null) {
            return zzgypVar;
        }
        zzgyp zzb2 = zzgye.zza().zzb((Class) objArr[i4 + 1]);
        this.zzd[i4] = zzb2;
        return zzb2;
    }

    private final Object zzy(Object obj, int i2, Object obj2, zzgzg zzgzgVar, Object obj3) {
        int i3 = this.zzc[i2];
        Object zzh = zzgzq.zzh(obj, zzu(i2) & 1048575);
        if (zzh == null || zzw(i2) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final int zza(Object obj) {
        int i2;
        int i3;
        int i4;
        int zzA;
        int zzA2;
        int zzB;
        int zzA3;
        int zzA4;
        int zzA5;
        int zzA6;
        int zzh;
        int zzg;
        int size;
        int zzA7;
        int zzA8;
        int zzA9;
        int zze;
        int zzA10;
        int zzA11;
        int i5;
        Unsafe unsafe = zzb;
        boolean z = false;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < this.zzc.length) {
            int zzu = zzu(i9);
            int zzt = zzt(zzu);
            int[] iArr = this.zzc;
            int i11 = iArr[i9];
            int i12 = iArr[i9 + 2];
            int i13 = i12 & i6;
            if (zzt <= 17) {
                if (i13 != i7) {
                    i8 = i13 == i6 ? 0 : unsafe.getInt(obj, i13);
                    i7 = i13;
                }
                i4 = 1 << (i12 >>> 20);
                i2 = i7;
                i3 = i8;
            } else {
                i2 = i7;
                i3 = i8;
                i4 = 0;
            }
            int i14 = zzu & i6;
            if (zzt >= zzgwe.DOUBLE_LIST_PACKED.zza()) {
                zzgwe.SINT64_LIST_PACKED.zza();
            }
            long j2 = i14;
            switch (zzt) {
                case 0:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 1:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 2:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzB = zzgvt.zzB(unsafe.getLong(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 3:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzB = zzgvt.zzB(unsafe.getLong(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 4:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzB = zzgvt.zzx(unsafe.getInt(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 5:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 6:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 7:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA4 = zzgvt.zzA(i11 << 3);
                        zzh = zzA4 + 1;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 8:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        int i15 = i11 << 3;
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof zzgve) {
                            int i16 = zzgvt.zzf;
                            int zzd = ((zzgve) object).zzd();
                            zzA5 = zzgvt.zzA(zzd) + zzd;
                            zzA6 = zzgvt.zzA(i15);
                            zzh = zzA6 + zzA5;
                            i10 += zzh;
                            i9 += 3;
                            i7 = i2;
                            i8 = i3;
                            z = false;
                            i6 = 1048575;
                        } else {
                            zzB = zzgvt.zzz((String) object);
                            zzA3 = zzgvt.zzA(i15);
                            zzh = zzA3 + zzB;
                            i10 += zzh;
                            i9 += 3;
                            i7 = i2;
                            i8 = i3;
                            z = false;
                            i6 = 1048575;
                        }
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 9:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzh = zzgyr.zzh(i11, unsafe.getObject(obj, j2), zzx(i9));
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 10:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzgve zzgveVar = (zzgve) unsafe.getObject(obj, j2);
                        int i17 = zzgvt.zzf;
                        int zzd2 = zzgveVar.zzd();
                        zzA5 = zzgvt.zzA(zzd2) + zzd2;
                        zzA6 = zzgvt.zzA(i11 << 3);
                        zzh = zzA6 + zzA5;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 11:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzB = zzgvt.zzA(unsafe.getInt(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 12:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzB = zzgvt.zzx(unsafe.getInt(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 13:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 14:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 15:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        int i18 = unsafe.getInt(obj, j2);
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzB = zzgvt.zzA((i18 >> 31) ^ (i18 + i18));
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 16:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        long j3 = unsafe.getLong(obj, j2);
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzB = zzgvt.zzB((j3 >> 63) ^ (j3 + j3));
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 17:
                    if (zzO(obj, i9, i2, i3, i4)) {
                        zzh = zzgvt.zzw(i11, (zzgxw) unsafe.getObject(obj, j2), zzx(i9));
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 18:
                    zzh = zzgyr.zzd(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 19:
                    zzh = zzgyr.zzb(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(obj, j2);
                    int i19 = zzgyr.zza;
                    if (list.size() != 0) {
                        zzg = zzgyr.zzg(list) + (list.size() * zzgvt.zzA(i11 << 3));
                        i10 += zzg;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzg = 0;
                    i10 += zzg;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j2);
                    int i20 = zzgyr.zza;
                    size = list2.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zzl(list2);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j2);
                    int i21 = zzgyr.zza;
                    size = list3.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zzf(list3);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 23:
                    zzh = zzgyr.zzd(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 24:
                    zzh = zzgyr.zzb(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j2);
                    int i22 = zzgyr.zza;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        zzh = size2 * (zzgvt.zzA(i11 << 3) + 1);
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j2);
                    int i23 = zzgyr.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        boolean z2 = list5 instanceof zzgxe;
                        zzg = zzgvt.zzA(i11 << 3) * size3;
                        if (z2) {
                            zzgxe zzgxeVar = (zzgxe) list5;
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object zzf = zzgxeVar.zzf(i24);
                                if (zzf instanceof zzgve) {
                                    int zzd3 = ((zzgve) zzf).zzd();
                                    zzg += zzgvt.zzA(zzd3) + zzd3;
                                } else {
                                    zzg += zzgvt.zzz((String) zzf);
                                }
                            }
                        } else {
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object obj2 = list5.get(i25);
                                if (obj2 instanceof zzgve) {
                                    int zzd4 = ((zzgve) obj2).zzd();
                                    zzg += zzgvt.zzA(zzd4) + zzd4;
                                } else {
                                    zzg += zzgvt.zzz((String) obj2);
                                }
                            }
                        }
                        i10 += zzg;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzg = 0;
                    i10 += zzg;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j2);
                    zzgyp zzx = zzx(i9);
                    int i26 = zzgyr.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        zzA8 = 0;
                    } else {
                        zzA8 = zzgvt.zzA(i11 << 3) * size4;
                        for (int i27 = 0; i27 < size4; i27++) {
                            Object obj3 = list6.get(i27);
                            if (obj3 instanceof zzgxc) {
                                int zza2 = ((zzgxc) obj3).zza();
                                zzA8 += zzgvt.zzA(zza2) + zza2;
                            } else {
                                zzA8 += zzgvt.zzy((zzgxw) obj3, zzx);
                            }
                        }
                    }
                    i10 += zzA8;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j2);
                    int i28 = zzgyr.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        zzA9 = 0;
                    } else {
                        zzA9 = size5 * zzgvt.zzA(i11 << 3);
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int zzd5 = ((zzgve) list7.get(i29)).zzd();
                            zzA9 += zzgvt.zzA(zzd5) + zzd5;
                        }
                    }
                    i10 += zzA9;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j2);
                    int i30 = zzgyr.zza;
                    size = list8.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zzk(list8);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    int i31 = zzgyr.zza;
                    size = list9.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zza(list9);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 31:
                    zzh = zzgyr.zzb(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 32:
                    zzh = zzgyr.zzd(i11, (List) unsafe.getObject(obj, j2), z);
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    int i32 = zzgyr.zza;
                    size = list10.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zzi(list10);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    int i33 = zzgyr.zza;
                    size = list11.size();
                    if (size != 0) {
                        zzA3 = zzgyr.zzj(list11);
                        zzA7 = zzgvt.zzA(i11 << 3);
                        zzB = size * zzA7;
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                    zzh = 0;
                    i10 += zzh;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 35:
                    zze = zzgyr.zze((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 36:
                    zze = zzgyr.zzc((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 37:
                    zze = zzgyr.zzg((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 38:
                    zze = zzgyr.zzl((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 39:
                    zze = zzgyr.zzf((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 40:
                    zze = zzgyr.zze((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 41:
                    zze = zzgyr.zzc((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    int i34 = zzgyr.zza;
                    zze = list12.size();
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 43:
                    zze = zzgyr.zzk((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 44:
                    zze = zzgyr.zza((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 45:
                    zze = zzgyr.zzc((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 46:
                    zze = zzgyr.zze((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 47:
                    zze = zzgyr.zzi((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 48:
                    zze = zzgyr.zzj((List) unsafe.getObject(obj, j2));
                    if (zze > 0) {
                        zzA10 = zzgvt.zzA(zze);
                        zzA11 = zzgvt.zzA(i11 << 3);
                        zzA9 = zzA11 + zzA10 + zze;
                        i10 += zzA9;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 49:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    zzgyp zzx2 = zzx(i9);
                    int i35 = zzgyr.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        i5 = 0;
                    } else {
                        i5 = 0;
                        for (int i36 = 0; i36 < size6; i36++) {
                            i5 += zzgvt.zzw(i11, (zzgxw) list13.get(i36), zzx2);
                        }
                    }
                    i10 += i5;
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 50:
                    zzgxq zzgxqVar = (zzgxq) unsafe.getObject(obj, j2);
                    if (zzgxqVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzgxqVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
                case 51:
                    if (zzR(obj, i11, i9)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 52:
                    if (zzR(obj, i11, i9)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 53:
                    if (zzR(obj, i11, i9)) {
                        zzB = zzgvt.zzB(zzv(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 54:
                    if (zzR(obj, i11, i9)) {
                        zzB = zzgvt.zzB(zzv(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 55:
                    if (zzR(obj, i11, i9)) {
                        zzB = zzgvt.zzx(zzp(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 56:
                    if (zzR(obj, i11, i9)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 57:
                    if (zzR(obj, i11, i9)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 58:
                    if (zzR(obj, i11, i9)) {
                        zzA4 = zzgvt.zzA(i11 << 3);
                        zzh = zzA4 + 1;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 59:
                    if (zzR(obj, i11, i9)) {
                        int i37 = i11 << 3;
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof zzgve) {
                            int i38 = zzgvt.zzf;
                            int zzd6 = ((zzgve) object2).zzd();
                            zzA5 = zzgvt.zzA(zzd6) + zzd6;
                            zzA6 = zzgvt.zzA(i37);
                            zzh = zzA6 + zzA5;
                            i10 += zzh;
                            i9 += 3;
                            i7 = i2;
                            i8 = i3;
                            z = false;
                            i6 = 1048575;
                        } else {
                            zzB = zzgvt.zzz((String) object2);
                            zzA3 = zzgvt.zzA(i37);
                            zzh = zzA3 + zzB;
                            i10 += zzh;
                            i9 += 3;
                            i7 = i2;
                            i8 = i3;
                            z = false;
                            i6 = 1048575;
                        }
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 60:
                    if (zzR(obj, i11, i9)) {
                        zzh = zzgyr.zzh(i11, unsafe.getObject(obj, j2), zzx(i9));
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 61:
                    if (zzR(obj, i11, i9)) {
                        zzgve zzgveVar2 = (zzgve) unsafe.getObject(obj, j2);
                        int i39 = zzgvt.zzf;
                        int zzd7 = zzgveVar2.zzd();
                        zzA5 = zzgvt.zzA(zzd7) + zzd7;
                        zzA6 = zzgvt.zzA(i11 << 3);
                        zzh = zzA6 + zzA5;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 62:
                    if (zzR(obj, i11, i9)) {
                        zzB = zzgvt.zzA(zzp(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 63:
                    if (zzR(obj, i11, i9)) {
                        zzB = zzgvt.zzx(zzp(obj, j2));
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 64:
                    if (zzR(obj, i11, i9)) {
                        zzA2 = zzgvt.zzA(i11 << 3);
                        zzh = zzA2 + 4;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 65:
                    if (zzR(obj, i11, i9)) {
                        zzA = zzgvt.zzA(i11 << 3);
                        zzh = zzA + 8;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 66:
                    if (zzR(obj, i11, i9)) {
                        int zzp = zzp(obj, j2);
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzB = zzgvt.zzA((zzp >> 31) ^ (zzp + zzp));
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 67:
                    if (zzR(obj, i11, i9)) {
                        long zzv = zzv(obj, j2);
                        zzA3 = zzgvt.zzA(i11 << 3);
                        zzB = zzgvt.zzB((zzv >> 63) ^ (zzv + zzv));
                        zzh = zzA3 + zzB;
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                case 68:
                    if (zzR(obj, i11, i9)) {
                        zzh = zzgvt.zzw(i11, (zzgxw) unsafe.getObject(obj, j2), zzx(i9));
                        i10 += zzh;
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    } else {
                        i9 += 3;
                        i7 = i2;
                        i8 = i3;
                        z = false;
                        i6 = 1048575;
                    }
                default:
                    i9 += 3;
                    i7 = i2;
                    i8 = i3;
                    z = false;
                    i6 = 1048575;
            }
        }
        zzgzg zzgzgVar = this.zzn;
        int zza3 = i10 + zzgzgVar.zza(zzgzgVar.zzd(obj));
        if (!this.zzh) {
            return zza3;
        }
        this.zzo.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final int zzb(Object obj) {
        int i2;
        long doubleToLongBits;
        int i3;
        int floatToIntBits;
        int i4;
        int i5 = 0;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int zzu = zzu(i6);
            int[] iArr = this.zzc;
            int i7 = 1048575 & zzu;
            int zzt = zzt(zzu);
            int i8 = iArr[i6];
            long j2 = i7;
            int i9 = 37;
            switch (zzt) {
                case 0:
                    i2 = i5 * 53;
                    doubleToLongBits = Double.doubleToLongBits(zzgzq.zzb(obj, j2));
                    byte[] bArr = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i5 * 53;
                    floatToIntBits = Float.floatToIntBits(zzgzq.zzc(obj, j2));
                    i5 = i3 + floatToIntBits;
                    break;
                case 2:
                    i2 = i5 * 53;
                    doubleToLongBits = zzgzq.zzf(obj, j2);
                    byte[] bArr2 = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i5 * 53;
                    doubleToLongBits = zzgzq.zzf(obj, j2);
                    byte[] bArr3 = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 5:
                    i2 = i5 * 53;
                    doubleToLongBits = zzgzq.zzf(obj, j2);
                    byte[] bArr4 = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 7:
                    i3 = i5 * 53;
                    floatToIntBits = zzgww.zza(zzgzq.zzz(obj, j2));
                    i5 = i3 + floatToIntBits;
                    break;
                case 8:
                    i3 = i5 * 53;
                    floatToIntBits = ((String) zzgzq.zzh(obj, j2)).hashCode();
                    i5 = i3 + floatToIntBits;
                    break;
                case 9:
                    i4 = i5 * 53;
                    Object zzh = zzgzq.zzh(obj, j2);
                    if (zzh != null) {
                        i9 = zzh.hashCode();
                    }
                    i5 = i4 + i9;
                    break;
                case 10:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                    i5 = i3 + floatToIntBits;
                    break;
                case 11:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 12:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 13:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 14:
                    i2 = i5 * 53;
                    doubleToLongBits = zzgzq.zzf(obj, j2);
                    byte[] bArr5 = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzd(obj, j2);
                    i5 = i3 + floatToIntBits;
                    break;
                case 16:
                    i2 = i5 * 53;
                    doubleToLongBits = zzgzq.zzf(obj, j2);
                    byte[] bArr6 = zzgww.zzd;
                    i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i5 * 53;
                    Object zzh2 = zzgzq.zzh(obj, j2);
                    if (zzh2 != null) {
                        i9 = zzh2.hashCode();
                    }
                    i5 = i4 + i9;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                    i5 = i3 + floatToIntBits;
                    break;
                case 50:
                    i3 = i5 * 53;
                    floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                    i5 = i3 + floatToIntBits;
                    break;
                case 51:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(zzn(obj, j2));
                        byte[] bArr7 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(zzo(obj, j2));
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = zzv(obj, j2);
                        byte[] bArr8 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = zzv(obj, j2);
                        byte[] bArr9 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = zzv(obj, j2);
                        byte[] bArr10 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzgww.zza(zzS(obj, j2));
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = ((String) zzgzq.zzh(obj, j2)).hashCode();
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = zzv(obj, j2);
                        byte[] bArr11 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzp(obj, j2);
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i8, i6)) {
                        i2 = i5 * 53;
                        doubleToLongBits = zzv(obj, j2);
                        byte[] bArr12 = zzgww.zzd;
                        i5 = i2 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i8, i6)) {
                        i3 = i5 * 53;
                        floatToIntBits = zzgzq.zzh(obj, j2).hashCode();
                        i5 = i3 + floatToIntBits;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i5 * 53) + this.zzn.zzd(obj).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0b5e, code lost:
    
        if (r5 == r0) goto L487;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0b60, code lost:
    
        r14.putInt(r7, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0b64, code lost:
    
        r11 = r12.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0b69, code lost:
    
        if (r11 >= r12.zzl) goto L565;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0b6b, code lost:
    
        zzy(r34, r12.zzj[r11], null, r12.zzn, r34);
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0b7e, code lost:
    
        if (r9 != 0) goto L496;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0b80, code lost:
    
        if (r6 != r10) goto L494;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0b87, code lost:
    
        throw com.google.android.gms.internal.ads.zzgwy.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0b8c, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0b88, code lost:
    
        if (r6 > r10) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0b8a, code lost:
    
        if (r8 != r9) goto L499;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0b91, code lost:
    
        throw com.google.android.gms.internal.ads.zzgwy.zzg();
     */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0adf  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0aee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0833 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0843 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zzc(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.ads.zzguq r39) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 3106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgxz.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.zzguq):int");
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final Object zze() {
        return ((zzgwm) this.zzg).zzaD();
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zzgwm) {
                zzgwm zzgwmVar = (zzgwm) obj;
                zzgwmVar.zzaV(Integer.MAX_VALUE);
                zzgwmVar.zza = 0;
                zzgwmVar.zzaT();
            }
            int[] iArr = this.zzc;
            for (int i2 = 0; i2 < iArr.length; i2 += 3) {
                int zzu = zzu(i2);
                int i3 = 1048575 & zzu;
                int zzt = zzt(zzu);
                long j2 = i3;
                if (zzt != 9) {
                    if (zzt != 60 && zzt != 68) {
                        switch (zzt) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.zzm.zzb(obj, j2);
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((zzgxq) object).zzc();
                                    unsafe.putObject(obj, j2, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (zzR(obj, this.zzc[i2], i2)) {
                        zzx(i2).zzf(zzb.getObject(obj, j2));
                    }
                }
                if (zzN(obj, i2)) {
                    zzx(i2).zzf(zzb.getObject(obj, j2));
                }
            }
            this.zzn.zzm(obj);
            if (this.zzh) {
                this.zzo.zze(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int zzu = zzu(i2);
            int i3 = 1048575 & zzu;
            int[] iArr = this.zzc;
            int zzt = zzt(zzu);
            int i4 = iArr[i2];
            long j2 = i3;
            switch (zzt) {
                case 0:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzr(obj, j2, zzgzq.zzb(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzs(obj, j2, zzgzq.zzc(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzu(obj, j2, zzgzq.zzf(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzu(obj, j2, zzgzq.zzf(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzu(obj, j2, zzgzq.zzf(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzp(obj, j2, zzgzq.zzz(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzv(obj, j2, zzgzq.zzh(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzE(obj, obj2, i2);
                    break;
                case 10:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzv(obj, j2, zzgzq.zzh(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzu(obj, j2, zzgzq.zzf(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzt(obj, j2, zzgzq.zzd(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzN(obj2, i2)) {
                        zzgzq.zzu(obj, j2, zzgzq.zzf(obj2, j2));
                        zzH(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzE(obj, obj2, i2);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzm.zzc(obj, obj2, j2);
                    break;
                case 50:
                    int i5 = zzgyr.zza;
                    zzgzq.zzv(obj, j2, zzgxr.zzb(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzR(obj2, i4, i2)) {
                        zzgzq.zzv(obj, j2, zzgzq.zzh(obj2, j2));
                        zzI(obj, i4, i2);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzF(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i4, i2)) {
                        zzgzq.zzv(obj, j2, zzgzq.zzh(obj2, j2));
                        zzI(obj, i4, i2);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzF(obj, obj2, i2);
                    break;
            }
        }
        zzgyr.zzq(this.zzn, obj, obj2);
        if (this.zzh) {
            this.zzo.zza(obj2);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0649 A[LOOP:2: B:38:0x0645->B:40:0x0649, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0611 A[Catch: all -> 0x0606, TryCatch #2 {all -> 0x0606, blocks: (B:17:0x05e5, B:46:0x060c, B:48:0x0611, B:49:0x0616), top: B:16:0x05e5 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x061c A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzgyp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzh(java.lang.Object r18, com.google.android.gms.internal.ads.zzgyh r19, com.google.android.gms.internal.ads.zzgvy r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgxz.zzh(java.lang.Object, com.google.android.gms.internal.ads.zzgyh, com.google.android.gms.internal.ads.zzgvy):void");
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final void zzi(Object obj, byte[] bArr, int i2, int i3, zzguq zzguqVar) throws IOException {
        zzc(obj, bArr, i2, i3, 0, zzguqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzs;
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int zzu = zzu(i2);
            long j2 = zzu & 1048575;
            switch (zzt(zzu)) {
                case 0:
                    if (zzL(obj, obj2, i2) && Double.doubleToLongBits(zzgzq.zzb(obj, j2)) == Double.doubleToLongBits(zzgzq.zzb(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzL(obj, obj2, i2) && Float.floatToIntBits(zzgzq.zzc(obj, j2)) == Float.floatToIntBits(zzgzq.zzc(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzL(obj, obj2, i2) && zzgzq.zzf(obj, j2) == zzgzq.zzf(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzL(obj, obj2, i2) && zzgzq.zzf(obj, j2) == zzgzq.zzf(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzL(obj, obj2, i2) && zzgzq.zzf(obj, j2) == zzgzq.zzf(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzL(obj, obj2, i2) && zzgzq.zzz(obj, j2) == zzgzq.zzz(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzL(obj, obj2, i2) && zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzL(obj, obj2, i2) && zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzL(obj, obj2, i2) && zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzL(obj, obj2, i2) && zzgzq.zzf(obj, j2) == zzgzq.zzf(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzL(obj, obj2, i2) && zzgzq.zzd(obj, j2) == zzgzq.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzL(obj, obj2, i2) && zzgzq.zzf(obj, j2) == zzgzq.zzf(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzL(obj, obj2, i2) && zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzs = zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2));
                    break;
                case 50:
                    zzs = zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long zzr = zzr(i2) & 1048575;
                    if (zzgzq.zzd(obj, zzr) == zzgzq.zzd(obj2, zzr) && zzgyr.zzs(zzgzq.zzh(obj, j2), zzgzq.zzh(obj2, j2))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzs) {
                return false;
            }
        }
        if (!this.zzn.zzd(obj).equals(this.zzn.zzd(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final boolean zzk(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i6];
            int i8 = iArr2[i7];
            int zzu = zzu(i7);
            int i9 = this.zzc[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = zzb.getInt(obj, i10);
                }
                i3 = i5;
                i2 = i10;
            } else {
                i2 = i4;
                i3 = i5;
            }
            if ((268435456 & zzu) != 0 && !zzO(obj, i7, i2, i3, i11)) {
                return false;
            }
            int zzt = zzt(zzu);
            if (zzt != 9 && zzt != 17) {
                if (zzt != 27) {
                    if (zzt == 60 || zzt == 68) {
                        if (zzR(obj, i8, i7) && !zzP(obj, zzu, zzx(i7))) {
                            return false;
                        }
                    } else if (zzt != 49) {
                        if (zzt == 50 && !((zzgxq) zzgzq.zzh(obj, zzu & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzgzq.zzh(obj, zzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzgyp zzx = zzx(i7);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zzx.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (zzO(obj, i7, i2, i3, i11) && !zzP(obj, zzu, zzx(i7))) {
                return false;
            }
            i6++;
            i4 = i2;
            i5 = i3;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgyp
    public final void zzm(Object obj, zzgvu zzgvuVar) throws IOException {
        int i2;
        int i3;
        int i4;
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int[] iArr = this.zzc;
        Unsafe unsafe = zzb;
        int i5 = 1048575;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i8 < iArr.length) {
            int zzu = zzu(i8);
            int[] iArr2 = this.zzc;
            int zzt = zzt(zzu);
            int i9 = iArr2[i8];
            if (zzt <= 17) {
                int i10 = iArr2[i8 + 2];
                int i11 = i10 & i5;
                if (i11 != i6) {
                    i7 = i11 == i5 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                i2 = i6;
                i3 = i7;
                i4 = 1 << (i10 >>> 20);
            } else {
                i2 = i6;
                i3 = i7;
                i4 = 0;
            }
            long j2 = zzu & i5;
            switch (zzt) {
                case 0:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzf(i9, zzgzq.zzb(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzo(i9, zzgzq.zzc(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzt(i9, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzJ(i9, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzr(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzm(i9, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzk(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzb(i9, zzgzq.zzz(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzT(i9, unsafe.getObject(obj, j2), zzgvuVar);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzv(i9, unsafe.getObject(obj, j2), zzx(i8));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzd(i9, (zzgve) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzH(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzi(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzw(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzy(i9, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzA(i9, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzC(i9, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i8, i2, i3, i4)) {
                        zzgvuVar.zzq(i9, unsafe.getObject(obj, j2), zzx(i8));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzgyr.zzu(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 19:
                    zzgyr.zzy(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 20:
                    zzgyr.zzA(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 21:
                    zzgyr.zzG(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 22:
                    zzgyr.zzz(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 23:
                    zzgyr.zzx(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 24:
                    zzgyr.zzw(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 25:
                    zzgyr.zzt(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 26:
                    int i12 = this.zzc[i8];
                    List list = (List) unsafe.getObject(obj, j2);
                    int i13 = zzgyr.zza;
                    if (list != null && !list.isEmpty()) {
                        zzgvuVar.zzG(i12, list);
                        break;
                    }
                    break;
                case 27:
                    int i14 = this.zzc[i8];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    zzgyp zzx = zzx(i8);
                    int i15 = zzgyr.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            zzgvuVar.zzv(i14, list2.get(i16), zzx);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i17 = this.zzc[i8];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    int i18 = zzgyr.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzgvuVar.zze(i17, list3);
                        break;
                    }
                    break;
                case 29:
                    zzgyr.zzF(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 30:
                    zzgyr.zzv(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 31:
                    zzgyr.zzB(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 32:
                    zzgyr.zzC(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 33:
                    zzgyr.zzD(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 34:
                    zzgyr.zzE(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, false);
                    break;
                case 35:
                    zzgyr.zzu(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 36:
                    zzgyr.zzy(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 37:
                    zzgyr.zzA(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 38:
                    zzgyr.zzG(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 39:
                    zzgyr.zzz(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 40:
                    zzgyr.zzx(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 41:
                    zzgyr.zzw(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 42:
                    zzgyr.zzt(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 43:
                    zzgyr.zzF(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 44:
                    zzgyr.zzv(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 45:
                    zzgyr.zzB(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 46:
                    zzgyr.zzC(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 47:
                    zzgyr.zzD(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 48:
                    zzgyr.zzE(this.zzc[i8], (List) unsafe.getObject(obj, j2), zzgvuVar, true);
                    break;
                case 49:
                    int i19 = this.zzc[i8];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    zzgyp zzx2 = zzx(i8);
                    int i20 = zzgyr.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            zzgvuVar.zzq(i19, list4.get(i21), zzx2);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzf(i9, zzn(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzo(i9, zzo(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzt(i9, zzv(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzJ(i9, zzv(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzr(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzm(i9, zzv(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzk(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzb(i9, zzS(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i9, i8)) {
                        zzT(i9, unsafe.getObject(obj, j2), zzgvuVar);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzv(i9, unsafe.getObject(obj, j2), zzx(i8));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzd(i9, (zzgve) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzH(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzi(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzw(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzy(i9, zzv(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzA(i9, zzp(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzC(i9, zzv(obj, j2));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i9, i8)) {
                        zzgvuVar.zzq(i9, unsafe.getObject(obj, j2), zzx(i8));
                        break;
                    } else {
                        break;
                    }
            }
            i8 += 3;
            i6 = i2;
            i7 = i3;
            i5 = 1048575;
        }
        zzgzg zzgzgVar = this.zzn;
        zzgzgVar.zzr(zzgzgVar.zzd(obj), zzgvuVar);
    }
}
