package hk.gov.gcis.rm.payment.paymentclient.webserver.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import hk.gov.gcis.rm.payment.types.IErrorCodes;
import hk.gov.gcis.rm.payment.types.IErrorDesc;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import hk.gov.gcis.rm.common.webserver.servlet.HttpServletBase;
import hk.gov.gcis.rm.payment.exception.PaymentException;
import hk.gov.gcis.rm.payment.exception.VerifyTokenFailedException;
import hk.gov.gcis.rm.payment.paymentclient.utils.IPaymentClient;
import hk.gov.gcis.rm.payment.paymentclient.utils.PaymentClient;

@WebServlet("/fpspayment/sample/retrieveFPSQRPayload")
public final class RetrieveFPSQRPayloadServlet extends HttpServletBase {

    private static final String ERR_MSG_TMPL = "Payment Exception when calling IPaymentClient#retrieveFPSQRPayload " +
                                               "e.getErrorCode() : %s e.getCause() : %s e.getMessage() : %s e.getCanRetry() : %s";

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) {
        String paymentToken = request.getParameter("paymentToken");
        response.setContentType("text/plain;charset=UTF-8");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Access-Control-Allow-Origin", "*");
        response.setDateHeader("Expires", 0);

        try {
            readFPSPayload(response, paymentToken);

        } catch (IOException ioE) {
            logError(ERR_MSG_TMPL.formatted(IErrorCodes.SYSTEM_EXCEPTION, IErrorDesc.SYSTEM_EXCEPTION, ioE.getMessage(), false));
        }
    }

    private void readFPSPayload(HttpServletResponse response, String paymentToken) throws IOException {
        PrintWriter out = response.getWriter();

        try {
            IPaymentClient client = new PaymentClient();
            String fpsQRPayload = client.retrieveFPSQRPayload(paymentToken);
            out.println(fpsQRPayload);

        } catch (PaymentException e) {
            out.println(e.getMessage());

            Throwable t = e.getCause();
            if (t instanceof VerifyTokenFailedException exception) {
                out.println(exception.getMessage());
                logWarn(ERR_MSG_TMPL.formatted(e.getErrorCode(), e.getCause(), e.getMessage(), e.getCanRetry()));
                
            } else {
                logError(ERR_MSG_TMPL.formatted(e.getErrorCode(), e.getCause(), e.getMessage(), e.getCanRetry()));    
            }
        }
    }
}
