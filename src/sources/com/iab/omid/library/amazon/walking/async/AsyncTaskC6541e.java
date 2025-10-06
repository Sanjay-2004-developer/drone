package com.iab.omid.library.amazon.walking.async;

import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.walking.async.e */
/* loaded from: classes3.dex */
public class AsyncTaskC6541e extends AbstractAsyncTaskC6537a {
    public AsyncTaskC6541e(AbstractAsyncTaskC6538b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m19204b(String str) {
        C6512c m19026c = C6512c.m19026c();
        if (m19026c != null) {
            for (C6502a c6502a : m19026c.m19029b()) {
                if (this.f13715c.contains(c6502a.getAdSessionId())) {
                    c6502a.getAdSessionStatePublisher().m19090a(str, this.f13717e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.f13716d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        m19204b(str);
        super.onPostExecute(str);
    }
}
