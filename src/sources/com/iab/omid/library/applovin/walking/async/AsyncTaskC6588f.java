package com.iab.omid.library.applovin.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.applovin.adsession.C6548a;
import com.iab.omid.library.applovin.internal.C6558c;
import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.applovin.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6588f extends AbstractAsyncTaskC6583a {
    public AsyncTaskC6588f(AbstractAsyncTaskC6584b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m19440b(String str) {
        C6558c m19261c = C6558c.m19261c();
        if (m19261c != null) {
            for (C6548a c6548a : m19261c.m19264b()) {
                if (this.f13843c.contains(c6548a.getAdSessionId())) {
                    c6548a.getAdSessionStatePublisher().m19330b(str, this.f13845e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6573c.m19366h(this.f13844d, this.f13847b.mo19433a())) {
            return null;
        }
        this.f13847b.mo19434a(this.f13844d);
        return this.f13844d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.applovin.walking.async.AbstractAsyncTaskC6584b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m19440b(str);
        }
        super.onPostExecute(str);
    }
}
