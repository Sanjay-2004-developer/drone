package com.iab.omid.library.bigosg.p301h.p302a;

import android.text.TextUtils;
import com.iab.omid.library.bigosg.p294b.C6615l;
import com.iab.omid.library.bigosg.p296c.C6617a;
import com.iab.omid.library.bigosg.p296c.C6621e;
import com.iab.omid.library.bigosg.p298e.C6628b;
import com.iab.omid.library.bigosg.p300g.AbstractC6634a;
import com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bigosg.h.a.f */
/* loaded from: classes3.dex */
public final class AsyncTaskC6643f extends AbstractAsyncTaskC6638a {
    public AsyncTaskC6643f(AbstractAsyncTaskC6639b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bigosg.p301h.p302a.AbstractAsyncTaskC6639b, android.os.AsyncTask
    /* renamed from: a */
    public final void onPostExecute(String str) {
        C6617a m19483a;
        if (!TextUtils.isEmpty(str) && (m19483a = C6617a.m19483a()) != null) {
            for (C6615l c6615l : Collections.unmodifiableCollection(m19483a.f13951a)) {
                if (this.f14012a.contains(c6615l.f13938f)) {
                    AbstractC6634a abstractC6634a = c6615l.f13935c;
                    if (this.f14014c >= abstractC6634a.f13989e) {
                        abstractC6634a.f13988d = AbstractC6634a.a.f13991b;
                        C6621e.m19493a().m19501b(abstractC6634a.m19537c(), str);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ String doInBackground(Object[] objArr) {
        if (C6628b.m19517b(this.f14013b, this.f14016e.mo19552a())) {
            return null;
        }
        this.f14016e.mo19553a(this.f14013b);
        return this.f14013b.toString();
    }
}
