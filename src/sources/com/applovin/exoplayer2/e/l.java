package com.applovin.exoplayer2.e;

import android.net.Uri;
import com.applovin.exoplayer2.e.l;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface l {
    public static final l ux = new l() { // from class: com.applovin.exoplayer2.e.l$$ExternalSyntheticLambda0
        @Override // com.applovin.exoplayer2.e.l
        public /* synthetic */ h[] a(Uri uri, Map map) {
            h[] createExtractors;
            createExtractors = createExtractors();
            return createExtractors;
        }

        @Override // com.applovin.exoplayer2.e.l
        public final h[] createExtractors() {
            return l.CC.ih();
        }
    };

    h[] a(Uri uri, Map<String, List<String>> map);

    h[] createExtractors();

    /* renamed from: com.applovin.exoplayer2.e.l$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            l lVar = l.ux;
        }

        public static /* synthetic */ h[] ih() {
            return new h[0];
        }
    }
}
