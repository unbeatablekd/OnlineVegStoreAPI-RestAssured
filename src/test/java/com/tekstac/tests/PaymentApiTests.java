package com.tekstac.tests;

import com.tekstac.config.ConfigReader;
import com.tekstac.services.AuthUtil;
import com.tekstac.services.PaymentService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class PaymentApiTests {

    private String token;
    private PaymentService paymentService;
    private int createdPaymentId = 10002; // default fallback id

    @BeforeClass
    public void setup() {
        token = AuthUtil.getAccessToken();
        paymentService = new PaymentService(ConfigReader.get("payment.baseUrl"));
    }

    @Test(priority = 1)
    public void testAddPayment() {
        Map<String, Object> form = new HashMap<>();
        form.put("paymentId", createdPaymentId);
        form.put("paymentAmount", 5000);
        form.put("paymentDesc", "Vegetables");
        form.put("paymentDate", "01/01/2022");
        form.put("customerName", "Peter");
        form.put("paymentStatus", "PAID");
        form.put("paymentMode", "UPI");

        Response resp = paymentService.addPayment(token, form);
        System.out.println("Add Payment Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.post.code")),
                "Add Payment failed: " + resp.asString());
    }

    @Test(priority = 2)
    public void testViewPaymentById() {
        Response resp = paymentService.viewPaymentById(token, createdPaymentId);
        System.out.println("View Payment By ID Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.get.code")),
                "View Payment By ID failed");
    }

    @Test(priority = 3)
    public void testViewPaymentList() {
        Response resp = paymentService.viewPaymentList(token);
        System.out.println("View Payment List Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.get.code")),
                "View Payment List failed");
        Assert.assertTrue(resp.asString().length() > 10, "Expected non-empty list");
    }

    @Test(priority = 4)
    public void testViewPaymentByMode() {
        Response resp = paymentService.viewPaymentByMode(token, "UPI");
        System.out.println("View Payment By Mode Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.get.code")),
                "View Payment By Mode failed");
    }

    @Test(priority = 5)
    public void testUpdatePaymentAmount() {
        Map<String, Object> form = new HashMap<>();
        form.put("paymentId", createdPaymentId);
        form.put("paymentAmount", 3000);

        Response resp = paymentService.updatePaymentAmount(token, form);
        System.out.println("Update Payment Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.put.code")),
                "Update Payment failed");
    }

    @Test(priority = 6)
    public void testDeletePayment() {
        Response resp = paymentService.deletePaymentById(token, createdPaymentId);
        System.out.println("Delete Payment Response:\n" + resp.asPrettyString());
        Assert.assertEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.delete.code")),
                "Delete Payment failed");
    }

    @Test(priority = 7)
    public void testViewPaymentByInvalidId() {
        Response resp = paymentService.viewPaymentById(token, 99999999);
        System.out.println("View Payment By Invalid ID Response:\n" + resp.asPrettyString());
        Assert.assertNotEquals(resp.statusCode(), Integer.parseInt(ConfigReader.get("expected.get.code")),
                "Invalid payment ID returned success");
    }
}
