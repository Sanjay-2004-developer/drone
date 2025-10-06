package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzffd {
    public zzffd() {
        try {
            zzgdt.zza();
        } catch (GeneralSecurityException e2) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to Configure Aead. ".concat(e2.toString()));
            com.google.android.gms.ads.internal.zzt.zzo().zzw(e2, "CryptoUtils.registerAead");
        }
    }

    public static final String zza() {
        zzgvb zzt = zzgve.zzt();
        try {
            zzgci.zzb(zzgcz.zzc(zzgcs.zza(zzgkq.zzb().zza("AES128_GCM"))), zzgch.zzb(zzt));
        } catch (IOException | GeneralSecurityException e2) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to generate key".concat(e2.toString()));
            com.google.android.gms.ads.internal.zzt.zzo().zzw(e2, "CryptoUtils.generateKey");
        }
        String encodeToString = Base64.encodeToString(zzt.zzb().zzA(), 11);
        zzt.zzc();
        return encodeToString;
    }

    @Nullable
    public static final String zzb(byte[] bArr, byte[] bArr2, String str, zzdtk zzdtkVar) {
        zzgcz zzc = zzc(str);
        if (zzc == null) {
            return null;
        }
        try {
            byte[] zza = ((zzgcf) zzc.zze(zzgls.zza(), zzgcf.class)).zza(bArr, bArr2);
            zzdtkVar.zza().put(ApsMetricsDataMap.APSMETRICS_FIELD_SCREENSIZE, "1");
            return new String(zza, C7963C.UTF8_NAME);
        } catch (UnsupportedEncodingException | GeneralSecurityException e2) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to decrypt ".concat(e2.toString()));
            com.google.android.gms.ads.internal.zzt.zzo().zzw(e2, "CryptoUtils.decrypt");
            zzdtkVar.zza().put("dsf", e2.toString());
            return null;
        }
    }

    @Nullable
    private static final zzgcz zzc(String str) {
        try {
            return zzgci.zza(zzgcg.zzb(Base64.decode(str, 11)));
        } catch (IOException | GeneralSecurityException e2) {
            com.google.android.gms.ads.internal.util.zze.zza("Failed to get keysethandle".concat(e2.toString()));
            com.google.android.gms.ads.internal.zzt.zzo().zzw(e2, "CryptoUtils.getHandle");
            return null;
        }
    }
}
