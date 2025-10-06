package com.iab.omid.library.amazon.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.amazon.adsession.C6502a;
import com.iab.omid.library.amazon.internal.C6512c;
import com.iab.omid.library.amazon.utils.C6527c;
import com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.amazon.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6542f extends AbstractAsyncTaskC6537a {
    public AsyncTaskC6542f(AbstractAsyncTaskC6538b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m19206b(String str) {
        C6512c m19026c = C6512c.m19026c();
        if (m19026c != null) {
            for (C6502a c6502a : m19026c.m19029b()) {
                if (this.f13715c.contains(c6502a.getAdSessionId())) {
                    c6502a.getAdSessionStatePublisher().m19096b(str, this.f13717e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6527c.m19132h(this.f13716d, this.f13719b.mo19199a())) {
            return null;
        }
        this.f13719b.mo19200a(this.f13716d);
        return this.f13716d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.amazon.walking.async.AbstractAsyncTaskC6538b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m19206b(str);
        }
        super.onPostExecute(str);
    }
}
