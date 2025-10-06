package com.iab.omid.library.vungle.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.vungle.adsession.C6786a;
import com.iab.omid.library.vungle.internal.C6796c;
import com.iab.omid.library.vungle.utils.C6811c;
import com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.vungle.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6826f extends AbstractAsyncTaskC6821a {
    public AsyncTaskC6826f(AbstractAsyncTaskC6822b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m20494b(String str) {
        C6796c m20314c = C6796c.m20314c();
        if (m20314c != null) {
            for (C6786a c6786a : m20314c.m20317b()) {
                if (this.f14526c.contains(c6786a.getAdSessionId())) {
                    c6786a.getAdSessionStatePublisher().m20384b(str, this.f14528e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6811c.m20420h(this.f14527d, this.f14530b.mo20487a())) {
            return null;
        }
        this.f14530b.mo20488a(this.f14527d);
        return this.f14527d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.vungle.walking.async.AbstractAsyncTaskC6822b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m20494b(str);
        }
        super.onPostExecute(str);
    }
}
