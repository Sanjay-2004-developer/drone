package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfzp;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
final class zzgbp extends zzfzp.zzi implements Runnable {
    private final Runnable zza;

    public zzgbp(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    protected final String zza() {
        return "task=[" + this.zza.toString() + C7198a.i.f17669e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Error | RuntimeException e2) {
            zzd(e2);
            throw e2;
        }
    }
}
