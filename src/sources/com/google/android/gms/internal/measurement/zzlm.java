package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* loaded from: classes2.dex */
final class zzlm<T> implements zzlu<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzmv.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzlj zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzkx zzm;
    private final zzml zzn;
    private final zzjp zzo;
    private final zzlo zzp;
    private final zzle zzq;

    private zzlm(int[] iArr, Object[] objArr, int i2, int i3, zzlj zzljVar, boolean z, boolean z2, int[] iArr2, int i4, int i5, zzlo zzloVar, zzkx zzkxVar, zzml zzmlVar, zzjp zzjpVar, zzle zzleVar, byte[] bArr) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i2;
        this.zzf = i3;
        this.zzi = z;
        boolean z3 = false;
        if (zzjpVar != null && zzjpVar.zzc(zzljVar)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzj = iArr2;
        this.zzk = i4;
        this.zzl = i5;
        this.zzp = zzloVar;
        this.zzm = zzkxVar;
        this.zzn = zzmlVar;
        this.zzo = zzjpVar;
        this.zzg = zzljVar;
        this.zzq = zzleVar;
    }

    private static int zzA(int i2) {
        return (i2 >>> 20) & 255;
    }

    private final int zzB(int i2) {
        return this.zzc[i2 + 1];
    }

    private static long zzC(Object obj, long j2) {
        return ((Long) zzmv.zzf(obj, j2)).longValue();
    }

    private final zzkg zzD(int i2) {
        int i3 = i2 / 3;
        return (zzkg) this.zzd[i3 + i3 + 1];
    }

    private final zzlu zzE(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        zzlu zzluVar = (zzlu) this.zzd[i4];
        if (zzluVar != null) {
            return zzluVar;
        }
        zzlu zzb2 = zzlr.zza().zzb((Class) this.zzd[i4 + 1]);
        this.zzd[i4] = zzb2;
        return zzb2;
    }

    private final Object zzF(int i2) {
        int i3 = i2 / 3;
        return this.zzd[i3 + i3];
    }

    private static Field zzG(Class cls, String str) {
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

    private final void zzH(Object obj, Object obj2, int i2) {
        long zzB = zzB(i2) & 1048575;
        if (zzO(obj2, i2)) {
            Object zzf = zzmv.zzf(obj, zzB);
            Object zzf2 = zzmv.zzf(obj2, zzB);
            if (zzf != null && zzf2 != null) {
                zzmv.zzs(obj, zzB, zzkk.zzg(zzf, zzf2));
                zzJ(obj, i2);
            } else if (zzf2 != null) {
                zzmv.zzs(obj, zzB, zzf2);
                zzJ(obj, i2);
            }
        }
    }

    private final void zzI(Object obj, Object obj2, int i2) {
        int zzB = zzB(i2);
        int i3 = this.zzc[i2];
        long j2 = zzB & 1048575;
        if (zzR(obj2, i3, i2)) {
            Object zzf = zzR(obj, i3, i2) ? zzmv.zzf(obj, j2) : null;
            Object zzf2 = zzmv.zzf(obj2, j2);
            if (zzf != null && zzf2 != null) {
                zzmv.zzs(obj, j2, zzkk.zzg(zzf, zzf2));
                zzK(obj, i3, i2);
            } else if (zzf2 != null) {
                zzmv.zzs(obj, j2, zzf2);
                zzK(obj, i3, i2);
            }
        }
    }

    private final void zzJ(Object obj, int i2) {
        int zzy = zzy(i2);
        long j2 = 1048575 & zzy;
        if (j2 == 1048575) {
            return;
        }
        zzmv.zzq(obj, j2, (1 << (zzy >>> 20)) | zzmv.zzc(obj, j2));
    }

    private final void zzK(Object obj, int i2, int i3) {
        zzmv.zzq(obj, zzy(i3) & 1048575, i2);
    }

    private final void zzL(Object obj, zznd zzndVar) throws IOException {
        int i2;
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < length) {
            int zzB = zzB(i4);
            int[] iArr = this.zzc;
            int i7 = iArr[i4];
            int zzA = zzA(zzB);
            if (zzA <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i3;
                if (i9 != i6) {
                    i5 = unsafe.getInt(obj, i9);
                    i6 = i9;
                }
                i2 = 1 << (i8 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = zzB & i3;
            switch (zzA) {
                case 0:
                    if ((i5 & i2) == 0) {
                        break;
                    } else {
                        zzndVar.zzf(i7, zzmv.zza(obj, j2));
                        continue;
                    }
                case 1:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzo(i7, zzmv.zzb(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzt(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzJ(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzr(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzm(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzk(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzb(i7, zzmv.zzw(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if ((i5 & i2) != 0) {
                        zzT(i7, unsafe.getObject(obj, j2), zzndVar);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzv(i7, unsafe.getObject(obj, j2), zzE(i4));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzd(i7, (zzjb) unsafe.getObject(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzH(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzi(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzw(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzy(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzA(i7, unsafe.getInt(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzC(i7, unsafe.getLong(obj, j2));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if ((i5 & i2) != 0) {
                        zzndVar.zzq(i7, unsafe.getObject(obj, j2), zzE(i4));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    zzlw.zzJ(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 19:
                    zzlw.zzN(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 20:
                    zzlw.zzQ(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 21:
                    zzlw.zzY(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 22:
                    zzlw.zzP(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 23:
                    zzlw.zzM(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 24:
                    zzlw.zzL(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 25:
                    zzlw.zzH(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    continue;
                case 26:
                    zzlw.zzW(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar);
                    break;
                case 27:
                    zzlw.zzR(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, zzE(i4));
                    break;
                case 28:
                    zzlw.zzI(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar);
                    break;
                case 29:
                    zzlw.zzX(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 30:
                    zzlw.zzK(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 31:
                    zzlw.zzS(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 32:
                    zzlw.zzT(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 33:
                    zzlw.zzU(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 34:
                    zzlw.zzV(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, false);
                    break;
                case 35:
                    zzlw.zzJ(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 36:
                    zzlw.zzN(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 37:
                    zzlw.zzQ(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 38:
                    zzlw.zzY(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 39:
                    zzlw.zzP(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 40:
                    zzlw.zzM(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 41:
                    zzlw.zzL(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 42:
                    zzlw.zzH(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 43:
                    zzlw.zzX(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 44:
                    zzlw.zzK(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 45:
                    zzlw.zzS(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 46:
                    zzlw.zzT(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 47:
                    zzlw.zzU(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 48:
                    zzlw.zzV(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, true);
                    break;
                case 49:
                    zzlw.zzO(this.zzc[i4], (List) unsafe.getObject(obj, j2), zzndVar, zzE(i4));
                    break;
                case 50:
                    zzM(zzndVar, i7, unsafe.getObject(obj, j2), i4);
                    break;
                case 51:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzf(i7, zzn(obj, j2));
                        break;
                    }
                    break;
                case 52:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzo(i7, zzo(obj, j2));
                        break;
                    }
                    break;
                case 53:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzt(i7, zzC(obj, j2));
                        break;
                    }
                    break;
                case 54:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzJ(i7, zzC(obj, j2));
                        break;
                    }
                    break;
                case 55:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzr(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 56:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzm(i7, zzC(obj, j2));
                        break;
                    }
                    break;
                case 57:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzk(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 58:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzb(i7, zzS(obj, j2));
                        break;
                    }
                    break;
                case 59:
                    if (zzR(obj, i7, i4)) {
                        zzT(i7, unsafe.getObject(obj, j2), zzndVar);
                        break;
                    }
                    break;
                case 60:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzv(i7, unsafe.getObject(obj, j2), zzE(i4));
                        break;
                    }
                    break;
                case 61:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzd(i7, (zzjb) unsafe.getObject(obj, j2));
                        break;
                    }
                    break;
                case 62:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzH(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 63:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzi(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 64:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzw(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 65:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzy(i7, zzC(obj, j2));
                        break;
                    }
                    break;
                case 66:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzA(i7, zzr(obj, j2));
                        break;
                    }
                    break;
                case 67:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzC(i7, zzC(obj, j2));
                        break;
                    }
                    break;
                case 68:
                    if (zzR(obj, i7, i4)) {
                        zzndVar.zzq(i7, unsafe.getObject(obj, j2), zzE(i4));
                        break;
                    }
                    break;
            }
            i4 += 3;
            i3 = 1048575;
        }
        zzml zzmlVar = this.zzn;
        zzmlVar.zzi(zzmlVar.zzc(obj), zzndVar);
    }

    private final void zzM(zznd zzndVar, int i2, Object obj, int i3) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private final boolean zzN(Object obj, Object obj2, int i2) {
        return zzO(obj, i2) == zzO(obj2, i2);
    }

    private final boolean zzO(Object obj, int i2) {
        int zzy = zzy(i2);
        long j2 = zzy & 1048575;
        if (j2 != 1048575) {
            return (zzmv.zzc(obj, j2) & (1 << (zzy >>> 20))) != 0;
        }
        int zzB = zzB(i2);
        long j3 = zzB & 1048575;
        switch (zzA(zzB)) {
            case 0:
                return Double.doubleToRawLongBits(zzmv.zza(obj, j3)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzmv.zzb(obj, j3)) != 0;
            case 2:
                return zzmv.zzd(obj, j3) != 0;
            case 3:
                return zzmv.zzd(obj, j3) != 0;
            case 4:
                return zzmv.zzc(obj, j3) != 0;
            case 5:
                return zzmv.zzd(obj, j3) != 0;
            case 6:
                return zzmv.zzc(obj, j3) != 0;
            case 7:
                return zzmv.zzw(obj, j3);
            case 8:
                Object zzf = zzmv.zzf(obj, j3);
                if (zzf instanceof String) {
                    return !((String) zzf).isEmpty();
                }
                if (zzf instanceof zzjb) {
                    return !zzjb.zzb.equals(zzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzmv.zzf(obj, j3) != null;
            case 10:
                return !zzjb.zzb.equals(zzmv.zzf(obj, j3));
            case 11:
                return zzmv.zzc(obj, j3) != 0;
            case 12:
                return zzmv.zzc(obj, j3) != 0;
            case 13:
                return zzmv.zzc(obj, j3) != 0;
            case 14:
                return zzmv.zzd(obj, j3) != 0;
            case 15:
                return zzmv.zzc(obj, j3) != 0;
            case 16:
                return zzmv.zzd(obj, j3) != 0;
            case 17:
                return zzmv.zzf(obj, j3) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzP(Object obj, int i2, int i3, int i4, int i5) {
        return i3 == 1048575 ? zzO(obj, i2) : (i4 & i5) != 0;
    }

    private static boolean zzQ(Object obj, int i2, zzlu zzluVar) {
        return zzluVar.zzk(zzmv.zzf(obj, i2 & 1048575));
    }

    private final boolean zzR(Object obj, int i2, int i3) {
        return zzmv.zzc(obj, (long) (zzy(i3) & 1048575)) == i2;
    }

    private static boolean zzS(Object obj, long j2) {
        return ((Boolean) zzmv.zzf(obj, j2)).booleanValue();
    }

    private static final void zzT(int i2, Object obj, zznd zzndVar) throws IOException {
        if (obj instanceof String) {
            zzndVar.zzF(i2, (String) obj);
        } else {
            zzndVar.zzd(i2, (zzjb) obj);
        }
    }

    static zzmm zzd(Object obj) {
        zzkc zzkcVar = (zzkc) obj;
        zzmm zzmmVar = zzkcVar.zzc;
        if (zzmmVar != zzmm.zzc()) {
            return zzmmVar;
        }
        zzmm zze = zzmm.zze();
        zzkcVar.zzc = zze;
        return zze;
    }

    static zzlm zzl(Class cls, zzlg zzlgVar, zzlo zzloVar, zzkx zzkxVar, zzml zzmlVar, zzjp zzjpVar, zzle zzleVar) {
        if (zzlgVar instanceof zzlt) {
            return zzm((zzlt) zzlgVar, zzloVar, zzkxVar, zzmlVar, zzjpVar, zzleVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.measurement.zzlm zzm(com.google.android.gms.internal.measurement.zzlt r34, com.google.android.gms.internal.measurement.zzlo r35, com.google.android.gms.internal.measurement.zzkx r36, com.google.android.gms.internal.measurement.zzml r37, com.google.android.gms.internal.measurement.zzjp r38, com.google.android.gms.internal.measurement.zzle r39) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlm.zzm(com.google.android.gms.internal.measurement.zzlt, com.google.android.gms.internal.measurement.zzlo, com.google.android.gms.internal.measurement.zzkx, com.google.android.gms.internal.measurement.zzml, com.google.android.gms.internal.measurement.zzjp, com.google.android.gms.internal.measurement.zzle):com.google.android.gms.internal.measurement.zzlm");
    }

    private static double zzn(Object obj, long j2) {
        return ((Double) zzmv.zzf(obj, j2)).doubleValue();
    }

    private static float zzo(Object obj, long j2) {
        return ((Float) zzmv.zzf(obj, j2)).floatValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int zzp(Object obj) {
        int i2;
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int i3;
        int zzu;
        int zzi;
        int zzz;
        int zzA8;
        int i4;
        int zzA9;
        int zzA10;
        int zzA11;
        int zzB2;
        int zzA12;
        int zzd2;
        int zzA13;
        int i5;
        Unsafe unsafe = zzb;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 1048575;
        while (i7 < this.zzc.length) {
            int zzB3 = zzB(i7);
            int[] iArr = this.zzc;
            int i11 = iArr[i7];
            int zzA14 = zzA(zzB3);
            if (zzA14 <= 17) {
                int i12 = iArr[i7 + 2];
                int i13 = i12 & i6;
                i2 = 1 << (i12 >>> 20);
                if (i13 != i10) {
                    i9 = unsafe.getInt(obj, i13);
                    i10 = i13;
                }
            } else {
                i2 = 0;
            }
            long j2 = zzB3 & i6;
            switch (zzA14) {
                case 0:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA = zzjj.zzA(i11 << 3);
                        zzA5 = zzA + 8;
                        i8 += zzA5;
                        break;
                    }
                case 1:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA2 = zzjj.zzA(i11 << 3);
                        zzA5 = zzA2 + 4;
                        i8 += zzA5;
                        break;
                    }
                case 2:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        long j3 = unsafe.getLong(obj, j2);
                        zzA3 = zzjj.zzA(i11 << 3);
                        zzB = zzjj.zzB(j3);
                        i8 += zzA3 + zzB;
                        break;
                    }
                case 3:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        long j4 = unsafe.getLong(obj, j2);
                        zzA3 = zzjj.zzA(i11 << 3);
                        zzB = zzjj.zzB(j4);
                        i8 += zzA3 + zzB;
                        break;
                    }
                case 4:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        int i14 = unsafe.getInt(obj, j2);
                        zzA4 = zzjj.zzA(i11 << 3);
                        zzv = zzjj.zzv(i14);
                        i3 = zzA4 + zzv;
                        i8 += i3;
                        break;
                    }
                case 5:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA = zzjj.zzA(i11 << 3);
                        zzA5 = zzA + 8;
                        i8 += zzA5;
                        break;
                    }
                case 6:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA2 = zzjj.zzA(i11 << 3);
                        zzA5 = zzA2 + 4;
                        i8 += zzA5;
                        break;
                    }
                case 7:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA5 = zzjj.zzA(i11 << 3) + 1;
                        i8 += zzA5;
                        break;
                    }
                case 8:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof zzjb) {
                            zzA6 = zzjj.zzA(i11 << 3);
                            zzd = ((zzjb) object).zzd();
                            zzA7 = zzjj.zzA(zzd);
                            i3 = zzA6 + zzA7 + zzd;
                            i8 += i3;
                            break;
                        } else {
                            zzA4 = zzjj.zzA(i11 << 3);
                            zzv = zzjj.zzy((String) object);
                            i3 = zzA4 + zzv;
                            i8 += i3;
                        }
                    }
                case 9:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA5 = zzlw.zzo(i11, unsafe.getObject(obj, j2), zzE(i7));
                        i8 += zzA5;
                        break;
                    }
                case 10:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzjb zzjbVar = (zzjb) unsafe.getObject(obj, j2);
                        zzA6 = zzjj.zzA(i11 << 3);
                        zzd = zzjbVar.zzd();
                        zzA7 = zzjj.zzA(zzd);
                        i3 = zzA6 + zzA7 + zzd;
                        i8 += i3;
                        break;
                    }
                case 11:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        int i15 = unsafe.getInt(obj, j2);
                        zzA4 = zzjj.zzA(i11 << 3);
                        zzv = zzjj.zzA(i15);
                        i3 = zzA4 + zzv;
                        i8 += i3;
                        break;
                    }
                case 12:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        int i16 = unsafe.getInt(obj, j2);
                        zzA4 = zzjj.zzA(i11 << 3);
                        zzv = zzjj.zzv(i16);
                        i3 = zzA4 + zzv;
                        i8 += i3;
                        break;
                    }
                case 13:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA2 = zzjj.zzA(i11 << 3);
                        zzA5 = zzA2 + 4;
                        i8 += zzA5;
                        break;
                    }
                case 14:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA = zzjj.zzA(i11 << 3);
                        zzA5 = zzA + 8;
                        i8 += zzA5;
                        break;
                    }
                case 15:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        int i17 = unsafe.getInt(obj, j2);
                        zzA4 = zzjj.zzA(i11 << 3);
                        zzv = zzjj.zzA((i17 >> 31) ^ (i17 + i17));
                        i3 = zzA4 + zzv;
                        i8 += i3;
                        break;
                    }
                case 16:
                    if ((i2 & i9) == 0) {
                        break;
                    } else {
                        long j5 = unsafe.getLong(obj, j2);
                        i8 += zzjj.zzA(i11 << 3) + zzjj.zzB((j5 >> 63) ^ (j5 + j5));
                        break;
                    }
                case 17:
                    if ((i9 & i2) == 0) {
                        break;
                    } else {
                        zzA5 = zzjj.zzu(i11, (zzlj) unsafe.getObject(obj, j2), zzE(i7));
                        i8 += zzA5;
                        break;
                    }
                case 18:
                    zzA5 = zzlw.zzh(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 19:
                    zzA5 = zzlw.zzf(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 20:
                    zzA5 = zzlw.zzm(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 21:
                    zzA5 = zzlw.zzx(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 22:
                    zzA5 = zzlw.zzk(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 23:
                    zzA5 = zzlw.zzh(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 24:
                    zzA5 = zzlw.zzf(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 25:
                    zzA5 = zzlw.zza(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzA5;
                    break;
                case 26:
                    zzu = zzlw.zzu(i11, (List) unsafe.getObject(obj, j2));
                    i8 += zzu;
                    break;
                case 27:
                    zzu = zzlw.zzp(i11, (List) unsafe.getObject(obj, j2), zzE(i7));
                    i8 += zzu;
                    break;
                case 28:
                    zzu = zzlw.zzc(i11, (List) unsafe.getObject(obj, j2));
                    i8 += zzu;
                    break;
                case 29:
                    zzu = zzlw.zzv(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 30:
                    zzu = zzlw.zzd(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 31:
                    zzu = zzlw.zzf(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 32:
                    zzu = zzlw.zzh(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 33:
                    zzu = zzlw.zzq(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 34:
                    zzu = zzlw.zzs(i11, (List) unsafe.getObject(obj, j2), false);
                    i8 += zzu;
                    break;
                case 35:
                    zzi = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 36:
                    zzi = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 37:
                    zzi = zzlw.zzn((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 38:
                    zzi = zzlw.zzy((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 39:
                    zzi = zzlw.zzl((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 40:
                    zzi = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 41:
                    zzi = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 42:
                    zzi = zzlw.zzb((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 43:
                    zzi = zzlw.zzw((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 44:
                    zzi = zzlw.zze((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 45:
                    zzi = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 46:
                    zzi = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 47:
                    zzi = zzlw.zzr((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 48:
                    zzi = zzlw.zzt((List) unsafe.getObject(obj, j2));
                    if (zzi > 0) {
                        zzz = zzjj.zzz(i11);
                        zzA8 = zzjj.zzA(zzi);
                        i4 = zzz + zzA8;
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 49:
                    zzu = zzlw.zzj(i11, (List) unsafe.getObject(obj, j2), zzE(i7));
                    i8 += zzu;
                    break;
                case 50:
                    zzle.zza(i11, unsafe.getObject(obj, j2), zzF(i7));
                    break;
                case 51:
                    if (zzR(obj, i11, i7)) {
                        zzA9 = zzjj.zzA(i11 << 3);
                        zzu = zzA9 + 8;
                        i8 += zzu;
                    }
                    break;
                case 52:
                    if (zzR(obj, i11, i7)) {
                        zzA10 = zzjj.zzA(i11 << 3);
                        zzu = zzA10 + 4;
                        i8 += zzu;
                    }
                    break;
                case 53:
                    if (zzR(obj, i11, i7)) {
                        long zzC = zzC(obj, j2);
                        zzA11 = zzjj.zzA(i11 << 3);
                        zzB2 = zzjj.zzB(zzC);
                        i8 += zzA11 + zzB2;
                    }
                    break;
                case 54:
                    if (zzR(obj, i11, i7)) {
                        long zzC2 = zzC(obj, j2);
                        zzA11 = zzjj.zzA(i11 << 3);
                        zzB2 = zzjj.zzB(zzC2);
                        i8 += zzA11 + zzB2;
                    }
                    break;
                case 55:
                    if (zzR(obj, i11, i7)) {
                        int zzr = zzr(obj, j2);
                        i4 = zzjj.zzA(i11 << 3);
                        zzi = zzjj.zzv(zzr);
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 56:
                    if (zzR(obj, i11, i7)) {
                        zzA9 = zzjj.zzA(i11 << 3);
                        zzu = zzA9 + 8;
                        i8 += zzu;
                    }
                    break;
                case 57:
                    if (zzR(obj, i11, i7)) {
                        zzA10 = zzjj.zzA(i11 << 3);
                        zzu = zzA10 + 4;
                        i8 += zzu;
                    }
                    break;
                case 58:
                    if (zzR(obj, i11, i7)) {
                        zzu = zzjj.zzA(i11 << 3) + 1;
                        i8 += zzu;
                    }
                    break;
                case 59:
                    if (zzR(obj, i11, i7)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof zzjb) {
                            zzA12 = zzjj.zzA(i11 << 3);
                            zzd2 = ((zzjb) object2).zzd();
                            zzA13 = zzjj.zzA(zzd2);
                            i5 = zzA12 + zzA13 + zzd2;
                            i8 += i5;
                        } else {
                            i4 = zzjj.zzA(i11 << 3);
                            zzi = zzjj.zzy((String) object2);
                            i5 = i4 + zzi;
                            i8 += i5;
                        }
                    }
                    break;
                case 60:
                    if (zzR(obj, i11, i7)) {
                        zzu = zzlw.zzo(i11, unsafe.getObject(obj, j2), zzE(i7));
                        i8 += zzu;
                    }
                    break;
                case 61:
                    if (zzR(obj, i11, i7)) {
                        zzjb zzjbVar2 = (zzjb) unsafe.getObject(obj, j2);
                        zzA12 = zzjj.zzA(i11 << 3);
                        zzd2 = zzjbVar2.zzd();
                        zzA13 = zzjj.zzA(zzd2);
                        i5 = zzA12 + zzA13 + zzd2;
                        i8 += i5;
                    }
                    break;
                case 62:
                    if (zzR(obj, i11, i7)) {
                        int zzr2 = zzr(obj, j2);
                        i4 = zzjj.zzA(i11 << 3);
                        zzi = zzjj.zzA(zzr2);
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 63:
                    if (zzR(obj, i11, i7)) {
                        int zzr3 = zzr(obj, j2);
                        i4 = zzjj.zzA(i11 << 3);
                        zzi = zzjj.zzv(zzr3);
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 64:
                    if (zzR(obj, i11, i7)) {
                        zzA10 = zzjj.zzA(i11 << 3);
                        zzu = zzA10 + 4;
                        i8 += zzu;
                    }
                    break;
                case 65:
                    if (zzR(obj, i11, i7)) {
                        zzA9 = zzjj.zzA(i11 << 3);
                        zzu = zzA9 + 8;
                        i8 += zzu;
                    }
                    break;
                case 66:
                    if (zzR(obj, i11, i7)) {
                        int zzr4 = zzr(obj, j2);
                        i4 = zzjj.zzA(i11 << 3);
                        zzi = zzjj.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i5 = i4 + zzi;
                        i8 += i5;
                    }
                    break;
                case 67:
                    if (zzR(obj, i11, i7)) {
                        long zzC3 = zzC(obj, j2);
                        i8 += zzjj.zzA(i11 << 3) + zzjj.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                    }
                    break;
                case 68:
                    if (zzR(obj, i11, i7)) {
                        zzu = zzjj.zzu(i11, (zzlj) unsafe.getObject(obj, j2), zzE(i7));
                        i8 += zzu;
                    }
                    break;
            }
            i7 += 3;
            i6 = 1048575;
        }
        zzml zzmlVar = this.zzn;
        int zza2 = i8 + zzmlVar.zza(zzmlVar.zzc(obj));
        if (!this.zzh) {
            return zza2;
        }
        this.zzo.zza(obj);
        throw null;
    }

    private final int zzq(Object obj) {
        int zzA;
        int zzA2;
        int zzA3;
        int zzB;
        int zzA4;
        int zzv;
        int zzA5;
        int zzA6;
        int zzd;
        int zzA7;
        int zzo;
        int zzz;
        int zzA8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int zzB2 = zzB(i4);
            int zzA9 = zzA(zzB2);
            int i5 = this.zzc[i4];
            long j2 = zzB2 & 1048575;
            if (zzA9 >= zzju.DOUBLE_LIST_PACKED.zza() && zzA9 <= zzju.SINT64_LIST_PACKED.zza()) {
                int i6 = this.zzc[i4 + 2];
            }
            switch (zzA9) {
                case 0:
                    if (zzO(obj, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i4)) {
                        long zzd2 = zzmv.zzd(obj, j2);
                        zzA3 = zzjj.zzA(i5 << 3);
                        zzB = zzjj.zzB(zzd2);
                        i3 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i4)) {
                        long zzd3 = zzmv.zzd(obj, j2);
                        zzA3 = zzjj.zzA(i5 << 3);
                        zzB = zzjj.zzB(zzd3);
                        i3 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i4)) {
                        int zzc = zzmv.zzc(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzv(zzc);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i4)) {
                        zzA5 = zzjj.zzA(i5 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (!zzO(obj, i4)) {
                        break;
                    } else {
                        Object zzf = zzmv.zzf(obj, j2);
                        if (zzf instanceof zzjb) {
                            zzA6 = zzjj.zzA(i5 << 3);
                            zzd = ((zzjb) zzf).zzd();
                            zzA7 = zzjj.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzjj.zzA(i5 << 3);
                            zzv = zzjj.zzy((String) zzf);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 9:
                    if (zzO(obj, i4)) {
                        zzo = zzlw.zzo(i5, zzmv.zzf(obj, j2), zzE(i4));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i4)) {
                        zzjb zzjbVar = (zzjb) zzmv.zzf(obj, j2);
                        zzA6 = zzjj.zzA(i5 << 3);
                        zzd = zzjbVar.zzd();
                        zzA7 = zzjj.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i4)) {
                        int zzc2 = zzmv.zzc(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzA(zzc2);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i4)) {
                        int zzc3 = zzmv.zzc(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzv(zzc3);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i4)) {
                        int zzc4 = zzmv.zzc(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzA((zzc4 >> 31) ^ (zzc4 + zzc4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i4)) {
                        long zzd4 = zzmv.zzd(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzB((zzd4 >> 63) ^ (zzd4 + zzd4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i4)) {
                        zzo = zzjj.zzu(i5, (zzlj) zzmv.zzf(obj, j2), zzE(i4));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzo = zzlw.zzh(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 19:
                    zzo = zzlw.zzf(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 20:
                    zzo = zzlw.zzm(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 21:
                    zzo = zzlw.zzx(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 22:
                    zzo = zzlw.zzk(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 23:
                    zzo = zzlw.zzh(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 24:
                    zzo = zzlw.zzf(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 25:
                    zzo = zzlw.zza(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 26:
                    zzo = zzlw.zzu(i5, (List) zzmv.zzf(obj, j2));
                    i3 += zzo;
                    break;
                case 27:
                    zzo = zzlw.zzp(i5, (List) zzmv.zzf(obj, j2), zzE(i4));
                    i3 += zzo;
                    break;
                case 28:
                    zzo = zzlw.zzc(i5, (List) zzmv.zzf(obj, j2));
                    i3 += zzo;
                    break;
                case 29:
                    zzo = zzlw.zzv(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 30:
                    zzo = zzlw.zzd(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 31:
                    zzo = zzlw.zzf(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 32:
                    zzo = zzlw.zzh(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 33:
                    zzo = zzlw.zzq(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 34:
                    zzo = zzlw.zzs(i5, (List) zzmv.zzf(obj, j2), false);
                    i3 += zzo;
                    break;
                case 35:
                    zzv = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    zzv = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    zzv = zzlw.zzn((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    zzv = zzlw.zzy((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    zzv = zzlw.zzl((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    zzv = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    zzv = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    zzv = zzlw.zzb((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    zzv = zzlw.zzw((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    zzv = zzlw.zze((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    zzv = zzlw.zzg((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    zzv = zzlw.zzi((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    zzv = zzlw.zzr((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    zzv = zzlw.zzt((List) unsafe.getObject(obj, j2));
                    if (zzv > 0) {
                        zzz = zzjj.zzz(i5);
                        zzA8 = zzjj.zzA(zzv);
                        zzA4 = zzz + zzA8;
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    zzo = zzlw.zzj(i5, (List) zzmv.zzf(obj, j2), zzE(i4));
                    i3 += zzo;
                    break;
                case 50:
                    zzle.zza(i5, zzmv.zzf(obj, j2), zzF(i4));
                    break;
                case 51:
                    if (zzR(obj, i5, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i5, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i5, i4)) {
                        long zzC = zzC(obj, j2);
                        zzA3 = zzjj.zzA(i5 << 3);
                        zzB = zzjj.zzB(zzC);
                        i3 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i5, i4)) {
                        long zzC2 = zzC(obj, j2);
                        zzA3 = zzjj.zzA(i5 << 3);
                        zzB = zzjj.zzB(zzC2);
                        i3 += zzA3 + zzB;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i5, i4)) {
                        int zzr = zzr(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzv(zzr);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i5, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i5, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i5, i4)) {
                        zzA5 = zzjj.zzA(i5 << 3);
                        zzo = zzA5 + 1;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!zzR(obj, i5, i4)) {
                        break;
                    } else {
                        Object zzf2 = zzmv.zzf(obj, j2);
                        if (zzf2 instanceof zzjb) {
                            zzA6 = zzjj.zzA(i5 << 3);
                            zzd = ((zzjb) zzf2).zzd();
                            zzA7 = zzjj.zzA(zzd);
                            i2 = zzA6 + zzA7 + zzd;
                            i3 += i2;
                            break;
                        } else {
                            zzA4 = zzjj.zzA(i5 << 3);
                            zzv = zzjj.zzy((String) zzf2);
                            i2 = zzA4 + zzv;
                            i3 += i2;
                        }
                    }
                case 60:
                    if (zzR(obj, i5, i4)) {
                        zzo = zzlw.zzo(i5, zzmv.zzf(obj, j2), zzE(i4));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i5, i4)) {
                        zzjb zzjbVar2 = (zzjb) zzmv.zzf(obj, j2);
                        zzA6 = zzjj.zzA(i5 << 3);
                        zzd = zzjbVar2.zzd();
                        zzA7 = zzjj.zzA(zzd);
                        i2 = zzA6 + zzA7 + zzd;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i5, i4)) {
                        int zzr2 = zzr(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzA(zzr2);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i5, i4)) {
                        int zzr3 = zzr(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzv(zzr3);
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i5, i4)) {
                        zzA2 = zzjj.zzA(i5 << 3);
                        zzo = zzA2 + 4;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i5, i4)) {
                        zzA = zzjj.zzA(i5 << 3);
                        zzo = zzA + 8;
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i5, i4)) {
                        int zzr4 = zzr(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzA((zzr4 >> 31) ^ (zzr4 + zzr4));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i5, i4)) {
                        long zzC3 = zzC(obj, j2);
                        zzA4 = zzjj.zzA(i5 << 3);
                        zzv = zzjj.zzB((zzC3 >> 63) ^ (zzC3 + zzC3));
                        i2 = zzA4 + zzv;
                        i3 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i5, i4)) {
                        zzo = zzjj.zzu(i5, (zzlj) zzmv.zzf(obj, j2), zzE(i4));
                        i3 += zzo;
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzml zzmlVar = this.zzn;
        return i3 + zzmlVar.zza(zzmlVar.zzc(obj));
    }

    private static int zzr(Object obj, long j2) {
        return ((Integer) zzmv.zzf(obj, j2)).intValue();
    }

    private final int zzs(Object obj, byte[] bArr, int i2, int i3, int i4, long j2, zzio zzioVar) throws IOException {
        Unsafe unsafe = zzb;
        Object zzF = zzF(i4);
        Object object = unsafe.getObject(obj, j2);
        if (!((zzld) object).zze()) {
            zzld zzb2 = zzld.zza().zzb();
            zzle.zzb(zzb2, object);
            unsafe.putObject(obj, j2, zzb2);
        }
        throw null;
    }

    private final int zzt(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j2, int i9, zzio zzioVar) throws IOException {
        Unsafe unsafe = zzb;
        long j3 = this.zzc[i9 + 2] & 1048575;
        switch (i8) {
            case 51:
                if (i6 == 1) {
                    unsafe.putObject(obj, j2, Double.valueOf(Double.longBitsToDouble(zzip.zzn(bArr, i2))));
                    unsafe.putInt(obj, j3, i5);
                    return i2 + 8;
                }
                break;
            case 52:
                if (i6 == 5) {
                    unsafe.putObject(obj, j2, Float.valueOf(Float.intBitsToFloat(zzip.zzb(bArr, i2))));
                    unsafe.putInt(obj, j3, i5);
                    return i2 + 4;
                }
                break;
            case 53:
            case 54:
                if (i6 == 0) {
                    int zzm = zzip.zzm(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, Long.valueOf(zzioVar.zzb));
                    unsafe.putInt(obj, j3, i5);
                    return zzm;
                }
                break;
            case 55:
            case 62:
                if (i6 == 0) {
                    int zzj = zzip.zzj(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, Integer.valueOf(zzioVar.zza));
                    unsafe.putInt(obj, j3, i5);
                    return zzj;
                }
                break;
            case 56:
            case 65:
                if (i6 == 1) {
                    unsafe.putObject(obj, j2, Long.valueOf(zzip.zzn(bArr, i2)));
                    unsafe.putInt(obj, j3, i5);
                    return i2 + 8;
                }
                break;
            case 57:
            case 64:
                if (i6 == 5) {
                    unsafe.putObject(obj, j2, Integer.valueOf(zzip.zzb(bArr, i2)));
                    unsafe.putInt(obj, j3, i5);
                    return i2 + 4;
                }
                break;
            case 58:
                if (i6 == 0) {
                    int zzm2 = zzip.zzm(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, Boolean.valueOf(zzioVar.zzb != 0));
                    unsafe.putInt(obj, j3, i5);
                    return zzm2;
                }
                break;
            case 59:
                if (i6 == 2) {
                    int zzj2 = zzip.zzj(bArr, i2, zzioVar);
                    int i10 = zzioVar.zza;
                    if (i10 == 0) {
                        unsafe.putObject(obj, j2, "");
                    } else {
                        if ((i7 & 536870912) != 0 && !zzna.zzf(bArr, zzj2, zzj2 + i10)) {
                            throw zzkm.zzc();
                        }
                        unsafe.putObject(obj, j2, new String(bArr, zzj2, i10, zzkk.zzb));
                        zzj2 += i10;
                    }
                    unsafe.putInt(obj, j3, i5);
                    return zzj2;
                }
                break;
            case 60:
                if (i6 == 2) {
                    int zzd = zzip.zzd(zzE(i9), bArr, i2, i3, zzioVar);
                    Object object = unsafe.getInt(obj, j3) == i5 ? unsafe.getObject(obj, j2) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j2, zzioVar.zzc);
                    } else {
                        unsafe.putObject(obj, j2, zzkk.zzg(object, zzioVar.zzc));
                    }
                    unsafe.putInt(obj, j3, i5);
                    return zzd;
                }
                break;
            case 61:
                if (i6 == 2) {
                    int zza2 = zzip.zza(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, zzioVar.zzc);
                    unsafe.putInt(obj, j3, i5);
                    return zza2;
                }
                break;
            case 63:
                if (i6 == 0) {
                    int zzj3 = zzip.zzj(bArr, i2, zzioVar);
                    int i11 = zzioVar.zza;
                    zzkg zzD = zzD(i9);
                    if (zzD == null || zzD.zza(i11)) {
                        unsafe.putObject(obj, j2, Integer.valueOf(i11));
                        unsafe.putInt(obj, j3, i5);
                    } else {
                        zzd(obj).zzh(i4, Long.valueOf(i11));
                    }
                    return zzj3;
                }
                break;
            case 66:
                if (i6 == 0) {
                    int zzj4 = zzip.zzj(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, Integer.valueOf(zzjf.zzb(zzioVar.zza)));
                    unsafe.putInt(obj, j3, i5);
                    return zzj4;
                }
                break;
            case 67:
                if (i6 == 0) {
                    int zzm3 = zzip.zzm(bArr, i2, zzioVar);
                    unsafe.putObject(obj, j2, Long.valueOf(zzjf.zzc(zzioVar.zzb)));
                    unsafe.putInt(obj, j3, i5);
                    return zzm3;
                }
                break;
            case 68:
                if (i6 == 3) {
                    int zzc = zzip.zzc(zzE(i9), bArr, i2, i3, (i4 & (-8)) | 4, zzioVar);
                    Object object2 = unsafe.getInt(obj, j3) == i5 ? unsafe.getObject(obj, j2) : null;
                    if (object2 == null) {
                        unsafe.putObject(obj, j2, zzioVar.zzc);
                    } else {
                        unsafe.putObject(obj, j2, zzkk.zzg(object2, zzioVar.zzc));
                    }
                    unsafe.putInt(obj, j3, i5);
                    return zzc;
                }
                break;
        }
        return i2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:65:0x0081. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [int] */
    private final int zzu(Object obj, byte[] bArr, int i2, int i3, zzio zzioVar) throws IOException {
        byte b2;
        int i4;
        int i5;
        int i6;
        Unsafe unsafe;
        int i7;
        int i8;
        int i9;
        int zzm;
        int zzd;
        int i10;
        int i11;
        int i12;
        zzlm<T> zzlmVar = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i13 = i3;
        zzio zzioVar2 = zzioVar;
        Unsafe unsafe2 = zzb;
        int i14 = 1048575;
        int i15 = -1;
        int i16 = i2;
        int i17 = -1;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1048575;
        while (i16 < i13) {
            int i21 = i16 + 1;
            byte b3 = bArr2[i16];
            if (b3 < 0) {
                i4 = zzip.zzk(b3, bArr2, i21, zzioVar2);
                b2 = zzioVar2.zza;
            } else {
                b2 = b3;
                i4 = i21;
            }
            int i22 = b2 >>> 3;
            int i23 = b2 & 7;
            int zzx = i22 > i17 ? zzlmVar.zzx(i22, i18 / 3) : zzlmVar.zzw(i22);
            if (zzx == i15) {
                i5 = i4;
                i6 = i22;
                unsafe = unsafe2;
                i7 = 0;
            } else {
                int[] iArr = zzlmVar.zzc;
                int i24 = iArr[zzx + 1];
                int zzA = zzA(i24);
                long j2 = i24 & i14;
                if (zzA <= 17) {
                    int i25 = iArr[zzx + 2];
                    int i26 = 1 << (i25 >>> 20);
                    int i27 = i25 & 1048575;
                    if (i27 != i20) {
                        if (i20 != 1048575) {
                            unsafe2.putInt(obj2, i20, i19);
                        }
                        if (i27 != 1048575) {
                            i19 = unsafe2.getInt(obj2, i27);
                        }
                        i20 = i27;
                    }
                    switch (zzA) {
                        case 0:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i9 = i4;
                            i6 = i22;
                            if (i23 == 1) {
                                zzmv.zzo(obj2, j2, Double.longBitsToDouble(zzip.zzn(bArr2, i9)));
                                i16 = i9 + 8;
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 1:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i9 = i4;
                            i6 = i22;
                            if (i23 == 5) {
                                zzmv.zzp(obj2, j2, Float.intBitsToFloat(zzip.zzb(bArr2, i9)));
                                i16 = i9 + 4;
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 2:
                        case 3:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i9 = i4;
                            i6 = i22;
                            if (i23 == 0) {
                                zzm = zzip.zzm(bArr2, i9, zzioVar2);
                                unsafe2.putLong(obj, j2, zzioVar2.zzb);
                                i19 |= i26;
                                i16 = zzm;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 4:
                        case 11:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i9 = i4;
                            i6 = i22;
                            if (i23 == 0) {
                                i16 = zzip.zzj(bArr2, i9, zzioVar2);
                                unsafe2.putInt(obj2, j2, zzioVar2.zza);
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 5:
                        case 14:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 1) {
                                i9 = i4;
                                unsafe2.putLong(obj, j2, zzip.zzn(bArr2, i4));
                                i16 = i9 + 8;
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 6:
                        case 13:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 5) {
                                unsafe2.putInt(obj2, j2, zzip.zzb(bArr2, i4));
                                i16 = i4 + 4;
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 7:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 0) {
                                i16 = zzip.zzm(bArr2, i4, zzioVar2);
                                zzmv.zzm(obj2, j2, zzioVar2.zzb != 0);
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 8:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 2) {
                                i16 = (536870912 & i24) == 0 ? zzip.zzg(bArr2, i4, zzioVar2) : zzip.zzh(bArr2, i4, zzioVar2);
                                unsafe2.putObject(obj2, j2, zzioVar2.zzc);
                                i19 |= i26;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 9:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 2) {
                                zzd = zzip.zzd(zzlmVar.zzE(i8), bArr2, i4, i13, zzioVar2);
                                Object object = unsafe2.getObject(obj2, j2);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j2, zzioVar2.zzc);
                                } else {
                                    unsafe2.putObject(obj2, j2, zzkk.zzg(object, zzioVar2.zzc));
                                }
                                i19 |= i26;
                                i16 = zzd;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 10:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 2) {
                                zzd = zzip.zza(bArr2, i4, zzioVar2);
                                unsafe2.putObject(obj2, j2, zzioVar2.zzc);
                                i19 |= i26;
                                i16 = zzd;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 12:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 0) {
                                zzd = zzip.zzj(bArr2, i4, zzioVar2);
                                unsafe2.putInt(obj2, j2, zzioVar2.zza);
                                i19 |= i26;
                                i16 = zzd;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 15:
                            zzioVar2 = zzioVar;
                            i8 = zzx;
                            i6 = i22;
                            if (i23 == 0) {
                                zzd = zzip.zzj(bArr2, i4, zzioVar2);
                                unsafe2.putInt(obj2, j2, zzjf.zzb(zzioVar2.zza));
                                i19 |= i26;
                                i16 = zzd;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                        case 16:
                            if (i23 != 0) {
                                i6 = i22;
                                i8 = zzx;
                                i9 = i4;
                                i5 = i9;
                                unsafe = unsafe2;
                                i7 = i8;
                                break;
                            } else {
                                zzioVar2 = zzioVar;
                                zzm = zzip.zzm(bArr2, i4, zzioVar2);
                                i8 = zzx;
                                i6 = i22;
                                unsafe2.putLong(obj, j2, zzjf.zzc(zzioVar2.zzb));
                                i19 |= i26;
                                i16 = zzm;
                                i18 = i8;
                                i17 = i6;
                                break;
                            }
                        default:
                            i6 = i22;
                            i8 = zzx;
                            i9 = i4;
                            i5 = i9;
                            unsafe = unsafe2;
                            i7 = i8;
                            break;
                    }
                } else {
                    zzioVar2 = zzioVar;
                    i8 = zzx;
                    int i28 = i4;
                    i6 = i22;
                    if (zzA == 27) {
                        if (i23 == 2) {
                            zzkj zzkjVar = (zzkj) unsafe2.getObject(obj2, j2);
                            if (!zzkjVar.zzc()) {
                                int size = zzkjVar.size();
                                zzkjVar = zzkjVar.zzd(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj2, j2, zzkjVar);
                            }
                            i16 = zzip.zze(zzlmVar.zzE(i8), b2, bArr, i28, i3, zzkjVar, zzioVar);
                            i19 = i19;
                            i18 = i8;
                            i17 = i6;
                        } else {
                            i10 = i28;
                            i11 = i19;
                            i12 = i20;
                            unsafe = unsafe2;
                            i7 = i8;
                        }
                    } else if (zzA <= 49) {
                        i11 = i19;
                        i12 = i20;
                        unsafe = unsafe2;
                        i7 = i8;
                        i16 = zzv(obj, bArr, i28, i3, b2, i6, i23, i8, i24, zzA, j2, zzioVar);
                        if (i16 != i28) {
                            obj2 = obj;
                            bArr2 = bArr;
                            i13 = i3;
                            zzioVar2 = zzioVar;
                            i20 = i12;
                            i17 = i6;
                            i19 = i11;
                            i18 = i7;
                            unsafe2 = unsafe;
                            i15 = -1;
                            i14 = 1048575;
                            zzlmVar = this;
                        } else {
                            i5 = i16;
                            i20 = i12;
                            i19 = i11;
                        }
                    } else {
                        i10 = i28;
                        i11 = i19;
                        i12 = i20;
                        unsafe = unsafe2;
                        i7 = i8;
                        if (zzA != 50) {
                            i16 = zzt(obj, bArr, i10, i3, b2, i6, i23, i24, zzA, j2, i7, zzioVar);
                            if (i16 != i10) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i13 = i3;
                                zzioVar2 = zzioVar;
                                i20 = i12;
                                i17 = i6;
                                i19 = i11;
                                i18 = i7;
                                unsafe2 = unsafe;
                                i15 = -1;
                                i14 = 1048575;
                                zzlmVar = this;
                            } else {
                                i5 = i16;
                                i20 = i12;
                                i19 = i11;
                            }
                        } else if (i23 == 2) {
                            i16 = zzs(obj, bArr, i10, i3, i7, j2, zzioVar);
                            if (i16 != i10) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i13 = i3;
                                zzioVar2 = zzioVar;
                                i20 = i12;
                                i17 = i6;
                                i19 = i11;
                                i18 = i7;
                                unsafe2 = unsafe;
                                i15 = -1;
                                i14 = 1048575;
                                zzlmVar = this;
                            } else {
                                i5 = i16;
                                i20 = i12;
                                i19 = i11;
                            }
                        }
                    }
                    i5 = i10;
                    i20 = i12;
                    i19 = i11;
                }
                i15 = -1;
                i14 = 1048575;
            }
            i16 = zzip.zzi(b2, bArr, i5, i3, zzd(obj), zzioVar);
            zzlmVar = this;
            obj2 = obj;
            bArr2 = bArr;
            i13 = i3;
            zzioVar2 = zzioVar;
            i17 = i6;
            i18 = i7;
            unsafe2 = unsafe;
            i15 = -1;
            i14 = 1048575;
        }
        int i29 = i19;
        int i30 = i20;
        Unsafe unsafe3 = unsafe2;
        if (i30 != 1048575) {
            unsafe3.putInt(obj, i30, i29);
        }
        if (i16 == i3) {
            return i16;
        }
        throw zzkm.zze();
    }

    private final int zzv(Object obj, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, long j2, int i8, long j3, zzio zzioVar) throws IOException {
        int i9;
        int i10;
        int i11;
        int i12;
        int zzj;
        int i13 = i2;
        Unsafe unsafe = zzb;
        zzkj zzkjVar = (zzkj) unsafe.getObject(obj, j3);
        if (!zzkjVar.zzc()) {
            int size = zzkjVar.size();
            zzkjVar = zzkjVar.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j3, zzkjVar);
        }
        switch (i8) {
            case 18:
            case 35:
                if (i6 == 2) {
                    zzjl zzjlVar = (zzjl) zzkjVar;
                    int zzj2 = zzip.zzj(bArr, i13, zzioVar);
                    int i14 = zzioVar.zza + zzj2;
                    while (zzj2 < i14) {
                        zzjlVar.zze(Double.longBitsToDouble(zzip.zzn(bArr, zzj2)));
                        zzj2 += 8;
                    }
                    if (zzj2 == i14) {
                        return zzj2;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 1) {
                    zzjl zzjlVar2 = (zzjl) zzkjVar;
                    zzjlVar2.zze(Double.longBitsToDouble(zzip.zzn(bArr, i2)));
                    while (true) {
                        i9 = i13 + 8;
                        if (i9 < i3) {
                            i13 = zzip.zzj(bArr, i9, zzioVar);
                            if (i4 == zzioVar.zza) {
                                zzjlVar2.zze(Double.longBitsToDouble(zzip.zzn(bArr, i13)));
                            }
                        }
                    }
                    return i9;
                }
                return i13;
            case 19:
            case 36:
                if (i6 == 2) {
                    zzjv zzjvVar = (zzjv) zzkjVar;
                    int zzj3 = zzip.zzj(bArr, i13, zzioVar);
                    int i15 = zzioVar.zza + zzj3;
                    while (zzj3 < i15) {
                        zzjvVar.zze(Float.intBitsToFloat(zzip.zzb(bArr, zzj3)));
                        zzj3 += 4;
                    }
                    if (zzj3 == i15) {
                        return zzj3;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 5) {
                    zzjv zzjvVar2 = (zzjv) zzkjVar;
                    zzjvVar2.zze(Float.intBitsToFloat(zzip.zzb(bArr, i2)));
                    while (true) {
                        i10 = i13 + 4;
                        if (i10 < i3) {
                            i13 = zzip.zzj(bArr, i10, zzioVar);
                            if (i4 == zzioVar.zza) {
                                zzjvVar2.zze(Float.intBitsToFloat(zzip.zzb(bArr, i13)));
                            }
                        }
                    }
                    return i10;
                }
                return i13;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i6 == 2) {
                    zzky zzkyVar = (zzky) zzkjVar;
                    int zzj4 = zzip.zzj(bArr, i13, zzioVar);
                    int i16 = zzioVar.zza + zzj4;
                    while (zzj4 < i16) {
                        zzj4 = zzip.zzm(bArr, zzj4, zzioVar);
                        zzkyVar.zzg(zzioVar.zzb);
                    }
                    if (zzj4 == i16) {
                        return zzj4;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 0) {
                    zzky zzkyVar2 = (zzky) zzkjVar;
                    int zzm = zzip.zzm(bArr, i13, zzioVar);
                    zzkyVar2.zzg(zzioVar.zzb);
                    while (zzm < i3) {
                        int zzj5 = zzip.zzj(bArr, zzm, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzm;
                        }
                        zzm = zzip.zzm(bArr, zzj5, zzioVar);
                        zzkyVar2.zzg(zzioVar.zzb);
                    }
                    return zzm;
                }
                return i13;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i6 == 2) {
                    return zzip.zzf(bArr, i13, zzkjVar, zzioVar);
                }
                if (i6 == 0) {
                    return zzip.zzl(i4, bArr, i2, i3, zzkjVar, zzioVar);
                }
                return i13;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i6 == 2) {
                    zzky zzkyVar3 = (zzky) zzkjVar;
                    int zzj6 = zzip.zzj(bArr, i13, zzioVar);
                    int i17 = zzioVar.zza + zzj6;
                    while (zzj6 < i17) {
                        zzkyVar3.zzg(zzip.zzn(bArr, zzj6));
                        zzj6 += 8;
                    }
                    if (zzj6 == i17) {
                        return zzj6;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 1) {
                    zzky zzkyVar4 = (zzky) zzkjVar;
                    zzkyVar4.zzg(zzip.zzn(bArr, i2));
                    while (true) {
                        i11 = i13 + 8;
                        if (i11 < i3) {
                            i13 = zzip.zzj(bArr, i11, zzioVar);
                            if (i4 == zzioVar.zza) {
                                zzkyVar4.zzg(zzip.zzn(bArr, i13));
                            }
                        }
                    }
                    return i11;
                }
                return i13;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i6 == 2) {
                    zzkd zzkdVar = (zzkd) zzkjVar;
                    int zzj7 = zzip.zzj(bArr, i13, zzioVar);
                    int i18 = zzioVar.zza + zzj7;
                    while (zzj7 < i18) {
                        zzkdVar.zzh(zzip.zzb(bArr, zzj7));
                        zzj7 += 4;
                    }
                    if (zzj7 == i18) {
                        return zzj7;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 5) {
                    zzkd zzkdVar2 = (zzkd) zzkjVar;
                    zzkdVar2.zzh(zzip.zzb(bArr, i2));
                    while (true) {
                        i12 = i13 + 4;
                        if (i12 < i3) {
                            i13 = zzip.zzj(bArr, i12, zzioVar);
                            if (i4 == zzioVar.zza) {
                                zzkdVar2.zzh(zzip.zzb(bArr, i13));
                            }
                        }
                    }
                    return i12;
                }
                return i13;
            case 25:
            case 42:
                if (i6 == 2) {
                    zziq zziqVar = (zziq) zzkjVar;
                    zzj = zzip.zzj(bArr, i13, zzioVar);
                    int i19 = zzioVar.zza + zzj;
                    while (zzj < i19) {
                        zzj = zzip.zzm(bArr, zzj, zzioVar);
                        zziqVar.zze(zzioVar.zzb != 0);
                    }
                    if (zzj != i19) {
                        throw zzkm.zzf();
                    }
                    return zzj;
                }
                if (i6 == 0) {
                    zziq zziqVar2 = (zziq) zzkjVar;
                    int zzm2 = zzip.zzm(bArr, i13, zzioVar);
                    zziqVar2.zze(zzioVar.zzb != 0);
                    while (zzm2 < i3) {
                        int zzj8 = zzip.zzj(bArr, zzm2, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzm2;
                        }
                        zzm2 = zzip.zzm(bArr, zzj8, zzioVar);
                        zziqVar2.zze(zzioVar.zzb != 0);
                    }
                    return zzm2;
                }
                return i13;
            case 26:
                if (i6 == 2) {
                    if ((j2 & IjkMediaMeta.AV_CH_STEREO_LEFT) == 0) {
                        i13 = zzip.zzj(bArr, i13, zzioVar);
                        int i20 = zzioVar.zza;
                        if (i20 < 0) {
                            throw zzkm.zzd();
                        }
                        if (i20 == 0) {
                            zzkjVar.add("");
                        } else {
                            zzkjVar.add(new String(bArr, i13, i20, zzkk.zzb));
                            i13 += i20;
                        }
                        while (i13 < i3) {
                            int zzj9 = zzip.zzj(bArr, i13, zzioVar);
                            if (i4 == zzioVar.zza) {
                                i13 = zzip.zzj(bArr, zzj9, zzioVar);
                                int i21 = zzioVar.zza;
                                if (i21 < 0) {
                                    throw zzkm.zzd();
                                }
                                if (i21 == 0) {
                                    zzkjVar.add("");
                                } else {
                                    zzkjVar.add(new String(bArr, i13, i21, zzkk.zzb));
                                    i13 += i21;
                                }
                            }
                        }
                    } else {
                        i13 = zzip.zzj(bArr, i13, zzioVar);
                        int i22 = zzioVar.zza;
                        if (i22 < 0) {
                            throw zzkm.zzd();
                        }
                        if (i22 == 0) {
                            zzkjVar.add("");
                        } else {
                            int i23 = i13 + i22;
                            if (!zzna.zzf(bArr, i13, i23)) {
                                throw zzkm.zzc();
                            }
                            zzkjVar.add(new String(bArr, i13, i22, zzkk.zzb));
                            i13 = i23;
                        }
                        while (i13 < i3) {
                            int zzj10 = zzip.zzj(bArr, i13, zzioVar);
                            if (i4 == zzioVar.zza) {
                                i13 = zzip.zzj(bArr, zzj10, zzioVar);
                                int i24 = zzioVar.zza;
                                if (i24 < 0) {
                                    throw zzkm.zzd();
                                }
                                if (i24 == 0) {
                                    zzkjVar.add("");
                                } else {
                                    int i25 = i13 + i24;
                                    if (!zzna.zzf(bArr, i13, i25)) {
                                        throw zzkm.zzc();
                                    }
                                    zzkjVar.add(new String(bArr, i13, i24, zzkk.zzb));
                                    i13 = i25;
                                }
                            }
                        }
                    }
                }
                return i13;
            case 27:
                if (i6 == 2) {
                    return zzip.zze(zzE(i7), i4, bArr, i2, i3, zzkjVar, zzioVar);
                }
                return i13;
            case 28:
                if (i6 == 2) {
                    int zzj11 = zzip.zzj(bArr, i13, zzioVar);
                    int i26 = zzioVar.zza;
                    if (i26 < 0) {
                        throw zzkm.zzd();
                    }
                    if (i26 > bArr.length - zzj11) {
                        throw zzkm.zzf();
                    }
                    if (i26 == 0) {
                        zzkjVar.add(zzjb.zzb);
                    } else {
                        zzkjVar.add(zzjb.zzl(bArr, zzj11, i26));
                        zzj11 += i26;
                    }
                    while (zzj11 < i3) {
                        int zzj12 = zzip.zzj(bArr, zzj11, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzj11;
                        }
                        zzj11 = zzip.zzj(bArr, zzj12, zzioVar);
                        int i27 = zzioVar.zza;
                        if (i27 < 0) {
                            throw zzkm.zzd();
                        }
                        if (i27 > bArr.length - zzj11) {
                            throw zzkm.zzf();
                        }
                        if (i27 == 0) {
                            zzkjVar.add(zzjb.zzb);
                        } else {
                            zzkjVar.add(zzjb.zzl(bArr, zzj11, i27));
                            zzj11 += i27;
                        }
                    }
                    return zzj11;
                }
                return i13;
            case 30:
            case 44:
                if (i6 != 2) {
                    if (i6 == 0) {
                        zzj = zzip.zzl(i4, bArr, i2, i3, zzkjVar, zzioVar);
                    }
                    return i13;
                }
                zzj = zzip.zzf(bArr, i13, zzkjVar, zzioVar);
                zzkc zzkcVar = (zzkc) obj;
                zzmm zzmmVar = zzkcVar.zzc;
                if (zzmmVar == zzmm.zzc()) {
                    zzmmVar = null;
                }
                Object zzC = zzlw.zzC(i5, zzkjVar, zzD(i7), zzmmVar, this.zzn);
                if (zzC != null) {
                    zzkcVar.zzc = (zzmm) zzC;
                    return zzj;
                }
                return zzj;
            case 33:
            case 47:
                if (i6 == 2) {
                    zzkd zzkdVar3 = (zzkd) zzkjVar;
                    int zzj13 = zzip.zzj(bArr, i13, zzioVar);
                    int i28 = zzioVar.zza + zzj13;
                    while (zzj13 < i28) {
                        zzj13 = zzip.zzj(bArr, zzj13, zzioVar);
                        zzkdVar3.zzh(zzjf.zzb(zzioVar.zza));
                    }
                    if (zzj13 == i28) {
                        return zzj13;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 0) {
                    zzkd zzkdVar4 = (zzkd) zzkjVar;
                    int zzj14 = zzip.zzj(bArr, i13, zzioVar);
                    zzkdVar4.zzh(zzjf.zzb(zzioVar.zza));
                    while (zzj14 < i3) {
                        int zzj15 = zzip.zzj(bArr, zzj14, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzj14;
                        }
                        zzj14 = zzip.zzj(bArr, zzj15, zzioVar);
                        zzkdVar4.zzh(zzjf.zzb(zzioVar.zza));
                    }
                    return zzj14;
                }
                return i13;
            case 34:
            case 48:
                if (i6 == 2) {
                    zzky zzkyVar5 = (zzky) zzkjVar;
                    int zzj16 = zzip.zzj(bArr, i13, zzioVar);
                    int i29 = zzioVar.zza + zzj16;
                    while (zzj16 < i29) {
                        zzj16 = zzip.zzm(bArr, zzj16, zzioVar);
                        zzkyVar5.zzg(zzjf.zzc(zzioVar.zzb));
                    }
                    if (zzj16 == i29) {
                        return zzj16;
                    }
                    throw zzkm.zzf();
                }
                if (i6 == 0) {
                    zzky zzkyVar6 = (zzky) zzkjVar;
                    int zzm3 = zzip.zzm(bArr, i13, zzioVar);
                    zzkyVar6.zzg(zzjf.zzc(zzioVar.zzb));
                    while (zzm3 < i3) {
                        int zzj17 = zzip.zzj(bArr, zzm3, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzm3;
                        }
                        zzm3 = zzip.zzm(bArr, zzj17, zzioVar);
                        zzkyVar6.zzg(zzjf.zzc(zzioVar.zzb));
                    }
                    return zzm3;
                }
                return i13;
            default:
                if (i6 == 3) {
                    zzlu zzE = zzE(i7);
                    int i30 = (i4 & (-8)) | 4;
                    int zzc = zzip.zzc(zzE, bArr, i2, i3, i30, zzioVar);
                    zzkjVar.add(zzioVar.zzc);
                    while (zzc < i3) {
                        int zzj18 = zzip.zzj(bArr, zzc, zzioVar);
                        if (i4 != zzioVar.zza) {
                            return zzc;
                        }
                        zzc = zzip.zzc(zzE, bArr, zzj18, i3, i30, zzioVar);
                        zzkjVar.add(zzioVar.zzc);
                    }
                    return zzc;
                }
                return i13;
        }
    }

    private final int zzw(int i2) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzz(i2, 0);
    }

    private final int zzx(int i2, int i3) {
        if (i2 < this.zze || i2 > this.zzf) {
            return -1;
        }
        return zzz(i2, i3);
    }

    private final int zzy(int i2) {
        return this.zzc[i2 + 2];
    }

    private final int zzz(int i2, int i3) {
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

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(Object obj) {
        return this.zzi ? zzq(obj) : zzp(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(Object obj) {
        int i2;
        int zzc;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int zzB = zzB(i4);
            int i5 = this.zzc[i4];
            long j2 = 1048575 & zzB;
            int i6 = 37;
            switch (zzA(zzB)) {
                case 0:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(Double.doubleToLongBits(zzmv.zza(obj, j2)));
                    i3 = i2 + zzc;
                    break;
                case 1:
                    i2 = i3 * 53;
                    zzc = Float.floatToIntBits(zzmv.zzb(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 2:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(zzmv.zzd(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 3:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(zzmv.zzd(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 4:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 5:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(zzmv.zzd(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 6:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 7:
                    i2 = i3 * 53;
                    zzc = zzkk.zza(zzmv.zzw(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 8:
                    i2 = i3 * 53;
                    zzc = ((String) zzmv.zzf(obj, j2)).hashCode();
                    i3 = i2 + zzc;
                    break;
                case 9:
                    Object zzf = zzmv.zzf(obj, j2);
                    if (zzf != null) {
                        i6 = zzf.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    zzc = zzmv.zzf(obj, j2).hashCode();
                    i3 = i2 + zzc;
                    break;
                case 11:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 12:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 13:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 14:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(zzmv.zzd(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 15:
                    i2 = i3 * 53;
                    zzc = zzmv.zzc(obj, j2);
                    i3 = i2 + zzc;
                    break;
                case 16:
                    i2 = i3 * 53;
                    zzc = zzkk.zzc(zzmv.zzd(obj, j2));
                    i3 = i2 + zzc;
                    break;
                case 17:
                    Object zzf2 = zzmv.zzf(obj, j2);
                    if (zzf2 != null) {
                        i6 = zzf2.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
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
                    i2 = i3 * 53;
                    zzc = zzmv.zzf(obj, j2).hashCode();
                    i3 = i2 + zzc;
                    break;
                case 50:
                    i2 = i3 * 53;
                    zzc = zzmv.zzf(obj, j2).hashCode();
                    i3 = i2 + zzc;
                    break;
                case 51:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(Double.doubleToLongBits(zzn(obj, j2)));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = Float.floatToIntBits(zzo(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(zzC(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(zzC(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(zzC(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zza(zzS(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = ((String) zzmv.zzf(obj, j2)).hashCode();
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzmv.zzf(obj, j2).hashCode();
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzmv.zzf(obj, j2).hashCode();
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(zzC(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzr(obj, j2);
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzkk.zzc(zzC(obj, j2));
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i5, i4)) {
                        i2 = i3 * 53;
                        zzc = zzmv.zzf(obj, j2).hashCode();
                        i3 = i2 + zzc;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.zzn.zzc(obj).hashCode();
        if (!this.zzh) {
            return hashCode;
        }
        this.zzo.zza(obj);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:211:0x0368, code lost:
    
        if (r0 != r21) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x036a, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r9 = r35;
        r1 = r18;
        r3 = r19;
        r5 = r21;
        r2 = r24;
        r6 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0384, code lost:
    
        r2 = r0;
        r7 = r18;
        r6 = r25;
        r0 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03b4, code lost:
    
        if (r0 != r15) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03d9, code lost:
    
        if (r0 != r15) goto L117;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zzc(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, com.google.android.gms.internal.measurement.zzio r35) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlm.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzio):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final Object zze() {
        return ((zzkc) this.zzg).zzl(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzf(Object obj) {
        int i2;
        int i3 = this.zzk;
        while (true) {
            i2 = this.zzl;
            if (i3 >= i2) {
                break;
            }
            long zzB = zzB(this.zzj[i3]) & 1048575;
            Object zzf = zzmv.zzf(obj, zzB);
            if (zzf != null) {
                ((zzld) zzf).zzc();
                zzmv.zzs(obj, zzB, zzf);
            }
            i3++;
        }
        int length = this.zzj.length;
        while (i2 < length) {
            this.zzm.zza(obj, this.zzj[i2]);
            i2++;
        }
        this.zzn.zzg(obj);
        if (this.zzh) {
            this.zzo.zzb(obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzh(Object obj, byte[] bArr, int i2, int i3, zzio zzioVar) throws IOException {
        if (this.zzi) {
            zzu(obj, bArr, i2, i3, zzioVar);
        } else {
            zzc(obj, bArr, i2, i3, 0, zzioVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzi(Object obj, zznd zzndVar) throws IOException {
        if (!this.zzi) {
            zzL(obj, zzndVar);
            return;
        }
        if (this.zzh) {
            this.zzo.zza(obj);
            throw null;
        }
        int length = this.zzc.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int zzB = zzB(i2);
            int i3 = this.zzc[i2];
            switch (zzA(zzB)) {
                case 0:
                    if (zzO(obj, i2)) {
                        zzndVar.zzf(i3, zzmv.zza(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj, i2)) {
                        zzndVar.zzo(i3, zzmv.zzb(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj, i2)) {
                        zzndVar.zzt(i3, zzmv.zzd(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj, i2)) {
                        zzndVar.zzJ(i3, zzmv.zzd(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj, i2)) {
                        zzndVar.zzr(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj, i2)) {
                        zzndVar.zzm(i3, zzmv.zzd(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj, i2)) {
                        zzndVar.zzk(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj, i2)) {
                        zzndVar.zzb(i3, zzmv.zzw(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj, i2)) {
                        zzT(i3, zzmv.zzf(obj, zzB & 1048575), zzndVar);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (zzO(obj, i2)) {
                        zzndVar.zzv(i3, zzmv.zzf(obj, zzB & 1048575), zzE(i2));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (zzO(obj, i2)) {
                        zzndVar.zzd(i3, (zzjb) zzmv.zzf(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj, i2)) {
                        zzndVar.zzH(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj, i2)) {
                        zzndVar.zzi(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj, i2)) {
                        zzndVar.zzw(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj, i2)) {
                        zzndVar.zzy(i3, zzmv.zzd(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj, i2)) {
                        zzndVar.zzA(i3, zzmv.zzc(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj, i2)) {
                        zzndVar.zzC(i3, zzmv.zzd(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (zzO(obj, i2)) {
                        zzndVar.zzq(i3, zzmv.zzf(obj, zzB & 1048575), zzE(i2));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    zzlw.zzJ(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 19:
                    zzlw.zzN(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 20:
                    zzlw.zzQ(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 21:
                    zzlw.zzY(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 22:
                    zzlw.zzP(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 23:
                    zzlw.zzM(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 24:
                    zzlw.zzL(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 25:
                    zzlw.zzH(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 26:
                    zzlw.zzW(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar);
                    break;
                case 27:
                    zzlw.zzR(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, zzE(i2));
                    break;
                case 28:
                    zzlw.zzI(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar);
                    break;
                case 29:
                    zzlw.zzX(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 30:
                    zzlw.zzK(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 31:
                    zzlw.zzS(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 32:
                    zzlw.zzT(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 33:
                    zzlw.zzU(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 34:
                    zzlw.zzV(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, false);
                    break;
                case 35:
                    zzlw.zzJ(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 36:
                    zzlw.zzN(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 37:
                    zzlw.zzQ(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 38:
                    zzlw.zzY(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 39:
                    zzlw.zzP(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 40:
                    zzlw.zzM(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 41:
                    zzlw.zzL(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 42:
                    zzlw.zzH(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 43:
                    zzlw.zzX(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 44:
                    zzlw.zzK(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 45:
                    zzlw.zzS(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 46:
                    zzlw.zzT(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 47:
                    zzlw.zzU(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 48:
                    zzlw.zzV(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, true);
                    break;
                case 49:
                    zzlw.zzO(i3, (List) zzmv.zzf(obj, zzB & 1048575), zzndVar, zzE(i2));
                    break;
                case 50:
                    zzM(zzndVar, i3, zzmv.zzf(obj, zzB & 1048575), i2);
                    break;
                case 51:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzf(i3, zzn(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzo(i3, zzo(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzt(i3, zzC(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzJ(i3, zzC(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzr(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzm(i3, zzC(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzk(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzb(i3, zzS(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (zzR(obj, i3, i2)) {
                        zzT(i3, zzmv.zzf(obj, zzB & 1048575), zzndVar);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzv(i3, zzmv.zzf(obj, zzB & 1048575), zzE(i2));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzd(i3, (zzjb) zzmv.zzf(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzH(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzi(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzw(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzy(i3, zzC(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzA(i3, zzr(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzC(i3, zzC(obj, zzB & 1048575));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (zzR(obj, i3, i2)) {
                        zzndVar.zzq(i3, zzmv.zzf(obj, zzB & 1048575), zzE(i2));
                        break;
                    } else {
                        break;
                    }
            }
        }
        zzml zzmlVar = this.zzn;
        zzmlVar.zzi(zzmlVar.zzc(obj), zzndVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzj(Object obj, Object obj2) {
        boolean zzZ;
        int length = this.zzc.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int zzB = zzB(i2);
            long j2 = zzB & 1048575;
            switch (zzA(zzB)) {
                case 0:
                    if (zzN(obj, obj2, i2) && Double.doubleToLongBits(zzmv.zza(obj, j2)) == Double.doubleToLongBits(zzmv.zza(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (zzN(obj, obj2, i2) && Float.floatToIntBits(zzmv.zzb(obj, j2)) == Float.floatToIntBits(zzmv.zzb(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (zzN(obj, obj2, i2) && zzmv.zzd(obj, j2) == zzmv.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (zzN(obj, obj2, i2) && zzmv.zzd(obj, j2) == zzmv.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (zzN(obj, obj2, i2) && zzmv.zzd(obj, j2) == zzmv.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (zzN(obj, obj2, i2) && zzmv.zzw(obj, j2) == zzmv.zzw(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (zzN(obj, obj2, i2) && zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (zzN(obj, obj2, i2) && zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (zzN(obj, obj2, i2) && zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (zzN(obj, obj2, i2) && zzmv.zzd(obj, j2) == zzmv.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (zzN(obj, obj2, i2) && zzmv.zzc(obj, j2) == zzmv.zzc(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (zzN(obj, obj2, i2) && zzmv.zzd(obj, j2) == zzmv.zzd(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (zzN(obj, obj2, i2) && zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2))) {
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
                    zzZ = zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2));
                    break;
                case 50:
                    zzZ = zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2));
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
                    long zzy = zzy(i2) & 1048575;
                    if (zzmv.zzc(obj, zzy) == zzmv.zzc(obj2, zzy) && zzlw.zzZ(zzmv.zzf(obj, j2), zzmv.zzf(obj2, j2))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!zzZ) {
                return false;
            }
        }
        if (!this.zzn.zzc(obj).equals(this.zzn.zzc(obj2))) {
            return false;
        }
        if (!this.zzh) {
            return true;
        }
        this.zzo.zza(obj);
        this.zzo.zza(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzk(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.zzk) {
            int i7 = this.zzj[i6];
            int i8 = this.zzc[i7];
            int zzB = zzB(i7);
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
            if ((268435456 & zzB) != 0 && !zzP(obj, i7, i2, i3, i11)) {
                return false;
            }
            int zzA = zzA(zzB);
            if (zzA != 9 && zzA != 17) {
                if (zzA != 27) {
                    if (zzA == 60 || zzA == 68) {
                        if (zzR(obj, i8, i7) && !zzQ(obj, zzB, zzE(i7))) {
                            return false;
                        }
                    } else if (zzA != 49) {
                        if (zzA == 50 && !((zzld) zzmv.zzf(obj, zzB & 1048575)).isEmpty()) {
                            throw null;
                        }
                    }
                }
                List list = (List) zzmv.zzf(obj, zzB & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzlu zzE = zzE(i7);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!zzE.zzk(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (zzP(obj, i7, i2, i3, i11) && !zzQ(obj, zzB, zzE(i7))) {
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

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzg(Object obj, Object obj2) {
        obj2.getClass();
        for (int i2 = 0; i2 < this.zzc.length; i2 += 3) {
            int zzB = zzB(i2);
            long j2 = 1048575 & zzB;
            int i3 = this.zzc[i2];
            switch (zzA(zzB)) {
                case 0:
                    if (zzO(obj2, i2)) {
                        zzmv.zzo(obj, j2, zzmv.zza(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (zzO(obj2, i2)) {
                        zzmv.zzp(obj, j2, zzmv.zzb(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (zzO(obj2, i2)) {
                        zzmv.zzr(obj, j2, zzmv.zzd(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (zzO(obj2, i2)) {
                        zzmv.zzr(obj, j2, zzmv.zzd(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (zzO(obj2, i2)) {
                        zzmv.zzr(obj, j2, zzmv.zzd(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (zzO(obj2, i2)) {
                        zzmv.zzm(obj, j2, zzmv.zzw(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (zzO(obj2, i2)) {
                        zzmv.zzs(obj, j2, zzmv.zzf(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    zzH(obj, obj2, i2);
                    break;
                case 10:
                    if (zzO(obj2, i2)) {
                        zzmv.zzs(obj, j2, zzmv.zzf(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (zzO(obj2, i2)) {
                        zzmv.zzr(obj, j2, zzmv.zzd(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (zzO(obj2, i2)) {
                        zzmv.zzq(obj, j2, zzmv.zzc(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (zzO(obj2, i2)) {
                        zzmv.zzr(obj, j2, zzmv.zzd(obj2, j2));
                        zzJ(obj, i2);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    zzH(obj, obj2, i2);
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
                    this.zzm.zzb(obj, obj2, j2);
                    break;
                case 50:
                    zzlw.zzaa(this.zzq, obj, obj2, j2);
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
                    if (zzR(obj2, i3, i2)) {
                        zzmv.zzs(obj, j2, zzmv.zzf(obj2, j2));
                        zzK(obj, i3, i2);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    zzI(obj, obj2, i2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzR(obj2, i3, i2)) {
                        zzmv.zzs(obj, j2, zzmv.zzf(obj2, j2));
                        zzK(obj, i3, i2);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    zzI(obj, obj2, i2);
                    break;
            }
        }
        zzlw.zzF(this.zzn, obj, obj2);
        if (this.zzh) {
            zzlw.zzE(this.zzo, obj, obj2);
        }
    }
}
