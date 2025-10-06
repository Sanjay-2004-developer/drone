package com.iab.omid.library.bytedance2.walking.async;

import android.text.TextUtils;
import com.iab.omid.library.bytedance2.adsession.C6648a;
import com.iab.omid.library.bytedance2.internal.C6658c;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b;
import java.util.HashSet;
import org.json.JSONObject;

/* renamed from: com.iab.omid.library.bytedance2.walking.async.f */
/* loaded from: classes3.dex */
public class AsyncTaskC6688f extends AbstractAsyncTaskC6683a {
    public AsyncTaskC6688f(AbstractAsyncTaskC6684b.b bVar, HashSet<String> hashSet, JSONObject jSONObject, long j2) {
        super(bVar, hashSet, jSONObject, j2);
    }

    /* renamed from: b */
    private void m19789b(String str) {
        C6658c m19609c = C6658c.m19609c();
        if (m19609c != null) {
            for (C6648a c6648a : m19609c.m19612b()) {
                if (this.f14148c.contains(c6648a.getAdSessionId())) {
                    c6648a.getAdSessionStatePublisher().m19679b(str, this.f14150e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (C6673c.m19715h(this.f14149d, this.f14152b.mo19782a())) {
            return null;
        }
        this.f14152b.mo19783a(this.f14149d);
        return this.f14149d.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.iab.omid.library.bytedance2.walking.async.AbstractAsyncTaskC6684b, android.os.AsyncTask
    /* renamed from: a */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            m19789b(str);
        }
        super.onPostExecute(str);
    }
}
