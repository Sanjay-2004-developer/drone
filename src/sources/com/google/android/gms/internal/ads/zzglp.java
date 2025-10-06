package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzglp implements zzglt {
    private final zzguk zza;
    private final zzgrr zzb;

    private zzglp(zzgrr zzgrrVar, zzguk zzgukVar) {
        this.zzb = zzgrrVar;
        this.zza = zzgukVar;
    }

    public static zzglp zza(zzgrr zzgrrVar) throws GeneralSecurityException {
        String zzh = zzgrrVar.zzh();
        Charset charset = zzgmd.zza;
        byte[] bArr = new byte[zzh.length()];
        for (int i2 = 0; i2 < zzh.length(); i2++) {
            char charAt = zzh.charAt(i2);
            if (charAt < '!' || charAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + charAt);
            }
            bArr[i2] = (byte) charAt;
        }
        return new zzglp(zzgrrVar, zzguk.zzb(bArr));
    }

    public static zzglp zzb(zzgrr zzgrrVar) {
        return new zzglp(zzgrrVar, zzgmd.zza(zzgrrVar.zzh()));
    }

    public final zzgrr zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzglt
    public final zzguk zzd() {
        return this.zza;
    }
}
