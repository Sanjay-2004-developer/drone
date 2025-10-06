package com.adcolony.sdk;

import android.location.Location;

@Deprecated
/* loaded from: classes.dex */
public class AdColonyUserMetadata {
    public static final String USER_EDUCATION_ASSOCIATES_DEGREE = "associates_degree";
    public static final String USER_EDUCATION_BACHELORS_DEGREE = "bachelors_degree";
    public static final String USER_EDUCATION_GRADE_SCHOOL = "grade_school";
    public static final String USER_EDUCATION_GRADUATE_DEGREE = "graduate_degree";
    public static final String USER_EDUCATION_HIGH_SCHOOL_DIPLOMA = "high_school_diploma";
    public static final String USER_EDUCATION_SOME_COLLEGE = "some_college";
    public static final String USER_EDUCATION_SOME_HIGH_SCHOOL = "some_high_school";
    public static final String USER_FEMALE = "female";
    public static final String USER_MALE = "male";
    public static final String USER_MARRIED = "married";
    public static final String USER_SINGLE = "single";

    /* renamed from: a */
    C0667e1 f192a = C0660c0.m309a();

    /* renamed from: b */
    C0670f1 f193b = C0660c0.m323b();

    /* renamed from: c */
    Location f194c;

    public AdColonyUserMetadata addUserInterest(String str) {
        if (C0711z0.m1082e(str)) {
            C0660c0.m316a(this.f192a, str);
            C0660c0.m318a(this.f193b, "adc_interests", this.f192a);
        }
        return this;
    }

    public AdColonyUserMetadata clearUserInterests() {
        C0667e1 m309a = C0660c0.m309a();
        this.f192a = m309a;
        C0660c0.m318a(this.f193b, "adc_interests", m309a);
        return this;
    }

    public Object getMetadata(String str) {
        return C0660c0.m336g(this.f193b, str);
    }

    public int getUserAge() {
        return C0660c0.m333d(this.f193b, "adc_age");
    }

    public int getUserAnnualHouseholdIncome() {
        return C0660c0.m333d(this.f193b, "adc_household_income");
    }

    public String getUserEducation() {
        return C0660c0.m337h(this.f193b, "adc_education");
    }

    public String getUserGender() {
        return C0660c0.m337h(this.f193b, "adc_gender");
    }

    public String[] getUserInterests() {
        return this.f192a.m439d();
    }

    public Location getUserLocation() {
        return this.f194c;
    }

    public String getUserMaritalStatus() {
        return C0660c0.m337h(this.f193b, "adc_marital_status");
    }

    public String getUserZipCode() {
        return C0660c0.m337h(this.f193b, "adc_zip");
    }

    public AdColonyUserMetadata setMetadata(String str, boolean z) {
        if (C0711z0.m1082e(str)) {
            C0660c0.m329b(this.f193b, str, z);
        }
        return this;
    }

    public AdColonyUserMetadata setUserAge(int i2) {
        setMetadata("adc_age", i2);
        return this;
    }

    public AdColonyUserMetadata setUserAnnualHouseholdIncome(int i2) {
        setMetadata("adc_household_income", i2);
        return this;
    }

    public AdColonyUserMetadata setUserEducation(String str) {
        if (C0711z0.m1082e(str)) {
            setMetadata("adc_education", str);
        }
        return this;
    }

    public AdColonyUserMetadata setUserGender(String str) {
        if (C0711z0.m1082e(str)) {
            setMetadata("adc_gender", str);
        }
        return this;
    }

    public AdColonyUserMetadata setUserLocation(Location location) {
        this.f194c = location;
        setMetadata("adc_longitude", location.getLongitude());
        setMetadata("adc_latitude", location.getLatitude());
        setMetadata("adc_speed", location.getSpeed());
        setMetadata("adc_altitude", location.getAltitude());
        setMetadata("adc_time", location.getTime());
        setMetadata("adc_accuracy", location.getAccuracy());
        return this;
    }

    public AdColonyUserMetadata setUserMaritalStatus(String str) {
        if (C0711z0.m1082e(str)) {
            setMetadata("adc_marital_status", str);
        }
        return this;
    }

    public AdColonyUserMetadata setUserZipCode(String str) {
        if (C0711z0.m1082e(str)) {
            setMetadata("adc_zip", str);
        }
        return this;
    }

    public AdColonyUserMetadata setMetadata(String str, double d2) {
        if (C0711z0.m1082e(str)) {
            C0660c0.m317a(this.f193b, str, d2);
        }
        return this;
    }

    public AdColonyUserMetadata setMetadata(String str, String str2) {
        if (C0711z0.m1082e(str2) && C0711z0.m1082e(str)) {
            C0660c0.m320a(this.f193b, str, str2);
        }
        return this;
    }
}
