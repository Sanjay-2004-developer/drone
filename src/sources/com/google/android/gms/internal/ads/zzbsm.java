package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-ads@@22.6.0 */
/* loaded from: classes2.dex */
public final class zzbsm extends zzbss {
    static final Set zza = CollectionUtils.setOf(C7198a.e.f17474c, C7198a.e.f17473b, "top-center", TtmlNode.CENTER, C7198a.e.f17476e, C7198a.e.f17475d, "bottom-center");
    private String zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private final Object zzj;
    private final zzcgv zzk;
    private final Activity zzl;
    private zzcik zzm;
    private ImageView zzn;
    private LinearLayout zzo;
    private final zzbst zzp;
    private PopupWindow zzq;
    private RelativeLayout zzr;
    private ViewGroup zzs;

    public zzbsm(zzcgv zzcgvVar, zzbst zzbstVar) {
        super(zzcgvVar, "resize");
        this.zzb = C7198a.e.f17473b;
        this.zzc = true;
        this.zzd = 0;
        this.zze = 0;
        this.zzf = -1;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = -1;
        this.zzj = new Object();
        this.zzk = zzcgvVar;
        this.zzl = zzcgvVar.zzi();
        this.zzp = zzbstVar;
    }

    public final void zza(boolean z) {
        synchronized (this.zzj) {
            PopupWindow popupWindow = this.zzq;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.zzr.removeView((View) this.zzk);
                ViewGroup viewGroup = this.zzs;
                if (viewGroup != null) {
                    viewGroup.removeView(this.zzn);
                    this.zzs.addView((View) this.zzk);
                    this.zzk.zzag(this.zzm);
                }
                if (z) {
                    zzk("default");
                    zzbst zzbstVar = this.zzp;
                    if (zzbstVar != null) {
                        zzbstVar.zzb();
                    }
                }
                this.zzq = null;
                this.zzr = null;
                this.zzs = null;
                this.zzo = null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x026d, code lost:
    
        zzg("Resize location out of screen or close button is not visible.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0273, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0294 A[Catch: all -> 0x0489, TryCatch #0 {, blocks: (B:4:0x0009, B:6:0x000d, B:7:0x0012, B:10:0x0014, B:12:0x001c, B:13:0x0021, B:15:0x0023, B:17:0x002f, B:18:0x0034, B:20:0x0036, B:22:0x003e, B:23:0x0043, B:25:0x0045, B:27:0x0053, B:28:0x0064, B:30:0x0072, B:31:0x0083, B:33:0x0091, B:34:0x00a2, B:36:0x00b0, B:37:0x00c1, B:39:0x00cf, B:40:0x00dd, B:42:0x00eb, B:43:0x00ed, B:45:0x00f1, B:47:0x00f5, B:49:0x00fd, B:52:0x0105, B:56:0x012d, B:62:0x0139, B:64:0x026d, B:65:0x0272, B:67:0x0274, B:69:0x0294, B:71:0x0298, B:73:0x02a5, B:74:0x02e2, B:89:0x039d, B:90:0x03cc, B:92:0x03e4, B:93:0x0405, B:95:0x040d, B:96:0x0414, B:97:0x043a, B:101:0x043d, B:103:0x045d, B:104:0x0472, B:106:0x03a4, B:107:0x03ab, B:108:0x03b2, B:109:0x03b9, B:110:0x03bf, B:111:0x03c6, B:128:0x02df, B:129:0x0474, B:130:0x0479, B:132:0x0140, B:134:0x0144, B:145:0x0197, B:146:0x01e7, B:147:0x01f2, B:149:0x01f5, B:151:0x01f8, B:153:0x01fd, B:156:0x0204, B:157:0x01a2, B:158:0x01b8, B:159:0x01c3, B:160:0x01ad, B:161:0x01bb, B:162:0x01c8, B:163:0x01dc, B:164:0x01ea, B:181:0x0218, B:185:0x0246, B:188:0x0256, B:189:0x024c, B:191:0x0254, B:192:0x023c, B:194:0x0242, B:196:0x0260, B:197:0x0266, B:198:0x047b, B:199:0x0480, B:201:0x0482, B:202:0x0487), top: B:3:0x0009, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzb(java.util.Map r19) {
        /*
            Method dump skipped, instructions count: 1216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbsm.zzb(java.util.Map):void");
    }

    public final void zzc(int i2, int i3, boolean z) {
        synchronized (this.zzj) {
            this.zzd = i2;
            this.zze = i3;
        }
    }

    public final void zzd(int i2, int i3) {
        this.zzd = i2;
        this.zze = i3;
    }

    public final boolean zze() {
        boolean z;
        synchronized (this.zzj) {
            z = this.zzq != null;
        }
        return z;
    }
}
