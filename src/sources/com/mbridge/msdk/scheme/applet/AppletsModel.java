package com.mbridge.msdk.scheme.applet;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.C7636b;
import com.mbridge.msdk.foundation.same.net.C7669l;
import com.mbridge.msdk.foundation.same.net.p346b.C7637a;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7723al;
import com.mbridge.msdk.scheme.report.AppletsReport;
import com.mbridge.msdk.scheme.request.AppletSchemeRequest;
import com.mbridge.msdk.scheme.response.AppletSchemeResponse;
import java.io.Serializable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AppletsModel implements Serializable {
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_0 = "0";
    private static final String DYNAMIC_VIEW_WX_IS_REDIRECT_1 = "1";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_EVENT_CALLBACK = "event_callback";
    private static final String DYNAMIC_VIEW_WX_QUERY_PARAM_INSTALL_CALLBACK = "install_callback";
    public static final int REQUEST_TYPE_CLICK = 1;
    public static final int REQUEST_TYPE_SHOW = 0;
    private static String TAG = "AppletsModel";
    private static final String URL_ENCODE_UTF_8 = "UTF-8";
    private static final String WX_MINIPROGRAM = "wx_miniprogram";
    private static final int WX_SCHEME_REQUEST_ERROR_CODE_44993 = 44993;
    private volatile IAppletSchemeCallBack appletSchemeCallBack;
    private final CampaignEx campaignEx;
    private Map<String, String> params;
    private String reBuildClickUrl;
    private final String requestId;
    private final String unitID;
    private boolean isRequestTimesMaxPerDay = false;
    private volatile boolean isRequesting = false;
    private volatile boolean isRequestSuccess = false;
    private int lastRequestType = -1;
    private boolean isSupportWxScheme = false;
    private boolean isUserClick = false;
    private String deepLink = "";

    public AppletsModel(CampaignEx campaignEx, String str, String str2) {
        this.campaignEx = campaignEx;
        this.unitID = str;
        this.requestId = str2;
    }

    public void requestWxAppletsScheme(int i2, IAppletSchemeCallBack iAppletSchemeCallBack) {
        if (this.campaignEx == null || TextUtils.isEmpty(this.unitID)) {
            return;
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26198d(TAG, "start request wx scheme");
        }
        this.isRequesting = true;
        if (iAppletSchemeCallBack != null) {
            this.appletSchemeCallBack = iAppletSchemeCallBack;
        }
        handlerSchemeRequestStart();
        AppletSchemeRequest appletSchemeRequest = new AppletSchemeRequest(C7535b.m25216d().m25238g());
        if (this.params == null) {
            this.params = getAppletsParamsAndBuildRequest(this.campaignEx);
        }
        if (this.params == null) {
            return;
        }
        if (isRequestTimesMaxPerDay()) {
            handlerSchemeRequestFailed(WX_SCHEME_REQUEST_ERROR_CODE_44993, "get wxscheme failed : request times is max");
            return;
        }
        this.lastRequestType = i2;
        appletSchemeRequest.get(1, C7658d.m25828a().f20766g, this.params, new C7636b(5000, 5000, 5000, 6000, 0), new DefaultAppletSchemeResponse(this));
    }

    public void setAppletSchemeCallBack(IAppletSchemeCallBack iAppletSchemeCallBack) {
        this.appletSchemeCallBack = iAppletSchemeCallBack;
    }

    public boolean isRequesting() {
        return this.isRequesting;
    }

    public void setRequestingFinish() {
        this.isRequesting = false;
    }

    public boolean isRequestSuccess() {
        return this.isRequestSuccess;
    }

    public String getReBuildClickUrl() {
        return this.reBuildClickUrl;
    }

    private void handlerSchemeRequestStart() {
        if (this.appletSchemeCallBack == null) {
            return;
        }
        try {
            this.appletSchemeCallBack.onAppletSchemeRequestStart();
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b(TAG, "handler wx scheme start exception ", e2);
            }
        }
        AppletsReport.reportAppletsLoadState(C7535b.m25216d().m25238g(), "start load wx scheme", this.unitID, this.requestId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerSchemeRequestNetworkError(C7637a c7637a) {
        int i2;
        String str;
        if (this.appletSchemeCallBack == null) {
            return;
        }
        if (c7637a != null) {
            i2 = c7637a.f20662a;
            str = c7637a.getMessage();
            if (i2 == 10) {
                str = "request timeout";
            }
        } else {
            i2 = -1;
            str = "unKnown";
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a(TAG, String.format("handlerSchemeRequestNetworkError network error by code %s and %s", String.valueOf(i2), str));
        }
        try {
            this.appletSchemeCallBack.onNetworkError(i2, "network error: " + str, this.reBuildClickUrl);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b(TAG, "handler wx scheme network error exception ", e2);
            }
        }
        AppletsReport.reportAppletsLoadState(C7535b.m25216d().m25238g(), String.format("network error by code %s and %s", String.valueOf(i2), str), this.unitID, this.requestId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerSchemeRequestResult(C7669l<JSONObject> c7669l) throws SchemeRequestException {
        JSONObject jSONObject = c7669l.f20825a;
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a("AppletsModel", "result: " + jSONObject.toString());
        }
        if (jSONObject.has("wx_scheme")) {
            String optString = jSONObject.optString("wx_scheme", "");
            if (TextUtils.isEmpty(optString)) {
                throw new SchemeRequestException("wx_scheme value is null");
            }
            this.isRequestSuccess = true;
            handlerSchemeRequestSuccess(optString);
            return;
        }
        int optInt = jSONObject.optInt("error_code", -1);
        String optString2 = jSONObject.optString("error_msg", "");
        if (optInt == WX_SCHEME_REQUEST_ERROR_CODE_44993) {
            this.isRequestTimesMaxPerDay = true;
        }
        handlerSchemeRequestFailed(optInt, optString2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerSchemeRequestFailed(int i2, String str) {
        if (this.appletSchemeCallBack == null) {
            return;
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a(TAG, String.format("handlerSchemeRequestFailed network error by code %s and %s", String.valueOf(i2), str));
        }
        try {
            this.appletSchemeCallBack.onAppletSchemeRequestFailed(i2, str, this.reBuildClickUrl);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b(TAG, "handler wx scheme failed exception  ", e2);
            }
        }
        AppletsReport.reportAppletsLoadState(C7535b.m25216d().m25238g(), String.format("network error by code %s and %s", String.valueOf(i2), str), this.unitID, this.requestId);
    }

    private void handlerSchemeRequestSuccess(String str) {
        if (this.appletSchemeCallBack == null) {
            return;
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a(TAG, "handlerSchemeRequestSuccess: " + str);
        }
        try {
            this.deepLink = str;
            this.appletSchemeCallBack.onAppletSchemeRequestSuccess(str);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b(TAG, "handler wx scheme success exception ", e2);
            }
        }
        AppletsReport.reportAppletsLoadState(C7535b.m25216d().m25238g(), "request wx scheme success", this.unitID, this.requestId);
    }

    public String getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerRequestNetworkError() {
        if (this.appletSchemeCallBack == null) {
            return;
        }
        if (MBridgeConstans.DEBUG) {
            C7712aa.m26192a(TAG, "handlerRequestNetworkError response or result is null");
        }
        try {
            this.appletSchemeCallBack.onNetworkError(1, "response or result is null", this.reBuildClickUrl);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b(TAG, "handler request network error exception ", e2);
            }
        }
        AppletsReport.reportAppletsLoadState(C7535b.m25216d().m25238g(), "response or result is null", this.unitID, this.requestId);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(27:11|(8:12|13|(4:15|16|(2:44|45)(10:20|21|22|23|(2:34|35)|27|28|(1:30)|31|32)|33)(1:52)|46|47|48|(1:50)|51)|53|54|55|(1:57)|58|59|60|61|(1:63)|64|65|66|67|(1:69)|70|71|72|73|(1:75)|76|(1:78)|79|80|81|51) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x00f9, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00fb, code lost:
    
        com.mbridge.msdk.foundation.tools.C7712aa.m26196b(com.mbridge.msdk.scheme.applet.AppletsModel.TAG, "create wechat app request param failed ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0100, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00db, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x00df, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00e1, code lost:
    
        com.mbridge.msdk.foundation.tools.C7712aa.m26196b(com.mbridge.msdk.scheme.applet.AppletsModel.TAG, "create wechat app request param failed ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x00e6, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x012d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0130, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0132, code lost:
    
        com.mbridge.msdk.foundation.tools.C7712aa.m26196b(com.mbridge.msdk.scheme.applet.AppletsModel.TAG, "create wechat app request param failed ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x010f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0113, code lost:
    
        if (com.mbridge.msdk.MBridgeConstans.DEBUG != false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0115, code lost:
    
        com.mbridge.msdk.foundation.tools.C7712aa.m26196b(com.mbridge.msdk.scheme.applet.AppletsModel.TAG, "create wechat app request param failed ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x011a, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00f5, code lost:
    
        r0 = move-exception;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map<java.lang.String, java.lang.String> getAppletsParamsAndBuildRequest(com.mbridge.msdk.foundation.entity.CampaignEx r20) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.scheme.applet.AppletsModel.getAppletsParamsAndBuildRequest(com.mbridge.msdk.foundation.entity.CampaignEx):java.util.Map");
    }

    private String reCreateClickUrl(String str) {
        return C7658d.m25828a().f20766g + "?" + str;
    }

    public boolean canRequestWxScheme(int i2) {
        if (!isSupportWxScheme()) {
            return false;
        }
        if (i2 != 0) {
            return i2 == 1;
        }
        return isCanRequestByTemplateUrl("2");
    }

    private boolean isCanRequestByLinkType() {
        CampaignEx campaignEx = this.campaignEx;
        if (campaignEx == null) {
            return false;
        }
        int linkType = campaignEx.getLinkType();
        return linkType == 8 || linkType == 9;
    }

    private boolean isCanRequestByClickUrl(String str) {
        try {
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx == null) {
                return false;
            }
            String clickURL = campaignEx.getClickURL();
            if (TextUtils.isEmpty(clickURL)) {
                return false;
            }
            return TextUtils.equals(C7723al.m26320a(clickURL, "wx_miniprogram"), str);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            C7712aa.m26196b(TAG, "query wx_miniprogram from click url exception ", e2);
            return false;
        }
    }

    private boolean isCanRequestByTemplateUrl(String str) {
        CampaignEx.C7587c rewardTemplateMode;
        try {
            CampaignEx campaignEx = this.campaignEx;
            if (campaignEx != null && (rewardTemplateMode = campaignEx.getRewardTemplateMode()) != null && !TextUtils.isEmpty(rewardTemplateMode.m25412e())) {
                return TextUtils.equals(C7723al.m26320a(rewardTemplateMode.m25412e(), MBridgeConstans.DYNAMIC_VIEW_REQ_WX_URL), str);
            }
            return false;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            C7712aa.m26196b(TAG, "query reqwxurl from template url exception ", e2);
            return false;
        }
    }

    public boolean isRequestTimesMaxPerDay() {
        return this.isRequestTimesMaxPerDay;
    }

    public boolean can(int i2) {
        if (isRequesting() || !canRequestWxScheme(i2)) {
            return false;
        }
        if (this.lastRequestType == -1) {
            return true;
        }
        if (isRequestSuccess()) {
            return false;
        }
        int i3 = this.lastRequestType;
        return (i3 == 0 && i2 == 1) || (i3 == 1 && i2 == 1 && this.isUserClick);
    }

    public void setUserClick(boolean z) {
        this.isUserClick = z;
    }

    public boolean isSupportWxScheme() {
        if (!this.isSupportWxScheme) {
            this.isSupportWxScheme = isCanRequestByClickUrl("1") && isCanRequestByLinkType();
        }
        return this.isSupportWxScheme;
    }

    public void clearRequestState() {
        this.isRequestSuccess = false;
        this.isRequesting = false;
        this.appletSchemeCallBack = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeRequestingState(boolean z) {
        this.isRequesting = z;
    }

    private static final class DefaultAppletSchemeResponse extends AppletSchemeResponse {
        private AppletsModel appletsModel;

        public DefaultAppletSchemeResponse(AppletsModel appletsModel) {
            this.appletsModel = appletsModel;
        }

        @Override // com.mbridge.msdk.scheme.response.AppletSchemeResponse, com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
        public final void onSuccess(C7669l<JSONObject> c7669l) {
            super.onSuccess(c7669l);
            AppletsModel appletsModel = this.appletsModel;
            if (appletsModel == null) {
                return;
            }
            appletsModel.changeRequestingState(false);
            if (c7669l == null || c7669l.f20825a == null) {
                this.appletsModel.handlerRequestNetworkError();
                return;
            }
            try {
                this.appletsModel.handlerSchemeRequestResult(c7669l);
            } catch (SchemeRequestException e2) {
                this.appletsModel.handlerSchemeRequestFailed(-2, e2.getMessage());
            }
        }

        @Override // com.mbridge.msdk.scheme.response.AppletSchemeResponse, com.mbridge.msdk.foundation.same.net.C7650f, com.mbridge.msdk.foundation.same.net.InterfaceC7643e
        public final void onError(C7637a c7637a) {
            super.onError(c7637a);
            AppletsModel appletsModel = this.appletsModel;
            if (appletsModel == null) {
                return;
            }
            appletsModel.changeRequestingState(false);
            this.appletsModel.handlerSchemeRequestNetworkError(c7637a);
        }
    }

    private static final class SchemeRequestException extends Exception {
        public SchemeRequestException(String str) {
            super(str);
        }
    }
}
