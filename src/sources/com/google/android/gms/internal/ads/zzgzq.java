package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jacoco.core.runtime.AgentOptions;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgzq {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzgzp zzf;
    private static final boolean zzg;
    private static final boolean zzh;
    private static final long zzi;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    static {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgzq.<clinit>():void");
    }

    private zzgzq() {
    }

    static boolean zzA() {
        return zzh;
    }

    static boolean zzB() {
        return zzg;
    }

    private static int zzC(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzD(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzE() {
        int i2 = zzgup.zza;
        Field zzF = zzF(Buffer.class, "effectiveDirectAddress");
        if (zzF != null) {
            return zzF;
        }
        Field zzF2 = zzF(Buffer.class, AgentOptions.ADDRESS);
        if (zzF2 == null || zzF2.getType() != Long.TYPE) {
            return null;
        }
        return zzF2;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzG(Object obj, long j2, byte b2) {
        zzgzp zzgzpVar = zzf;
        long j3 = (-4) & j2;
        int i2 = zzgzpVar.zza.getInt(obj, j3);
        int i3 = ((~((int) j2)) & 3) << 3;
        zzgzpVar.zza.putInt(obj, j3, ((255 & b2) << i3) | (i2 & (~(255 << i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzH(Object obj, long j2, byte b2) {
        zzgzp zzgzpVar = zzf;
        long j3 = (-4) & j2;
        int i2 = (((int) j2) & 3) << 3;
        zzgzpVar.zza.putInt(obj, j3, ((255 & b2) << i2) | (zzgzpVar.zza.getInt(obj, j3) & (~(255 << i2))));
    }

    static byte zza(long j2) {
        return zzf.zza(j2);
    }

    static double zzb(Object obj, long j2) {
        return zzf.zzb(obj, j2);
    }

    static float zzc(Object obj, long j2) {
        return zzf.zzc(obj, j2);
    }

    static int zzd(Object obj, long j2) {
        return zzf.zza.getInt(obj, j2);
    }

    static long zze(ByteBuffer byteBuffer) {
        zzgzp zzgzpVar = zzf;
        return zzgzpVar.zza.getLong(byteBuffer, zzi);
    }

    static long zzf(Object obj, long j2) {
        return zzf.zza.getLong(obj, j2);
    }

    static Object zzg(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    static Object zzh(Object obj, long j2) {
        return zzf.zza.getObject(obj, j2);
    }

    static Unsafe zzi() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzgzm());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void zzj(Throwable th) {
        Logger.getLogger(zzgzq.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void zzo(long j2, byte[] bArr, long j3, long j4) {
        zzf.zzd(j2, bArr, j3, j4);
    }

    static void zzp(Object obj, long j2, boolean z) {
        zzf.zze(obj, j2, z);
    }

    static void zzq(byte[] bArr, long j2, byte b2) {
        zzf.zzf(bArr, zza + j2, b2);
    }

    static void zzr(Object obj, long j2, double d2) {
        zzf.zzg(obj, j2, d2);
    }

    static void zzs(Object obj, long j2, float f2) {
        zzf.zzh(obj, j2, f2);
    }

    static void zzt(Object obj, long j2, int i2) {
        zzf.zza.putInt(obj, j2, i2);
    }

    static void zzu(Object obj, long j2, long j3) {
        zzf.zza.putLong(obj, j2, j3);
    }

    static void zzv(Object obj, long j2, Object obj2) {
        zzf.zza.putObject(obj, j2, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zzw(Object obj, long j2) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j2) >>> ((int) (((~j2) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zzx(Object obj, long j2) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j2) >>> ((int) ((j2 & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzy(Class cls) {
        int i2 = zzgup.zza;
        try {
            Class cls2 = zzd;
            cls2.getMethod("peekLong", cls, Boolean.TYPE);
            cls2.getMethod("pokeLong", cls, Long.TYPE, Boolean.TYPE);
            cls2.getMethod("pokeInt", cls, Integer.TYPE, Boolean.TYPE);
            cls2.getMethod("peekInt", cls, Boolean.TYPE);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            cls2.getMethod("peekByteArray", cls, byte[].class, Integer.TYPE, Integer.TYPE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static boolean zzz(Object obj, long j2) {
        return zzf.zzi(obj, j2);
    }
}
