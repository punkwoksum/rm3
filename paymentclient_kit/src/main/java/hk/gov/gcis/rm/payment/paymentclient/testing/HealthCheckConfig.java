package hk.gov.gcis.rm.payment.paymentclient.testing;

/**
 * The Class Health Check Config for FI.
 */
class HealthCheckConfig {
	final String url;
	final int expectedResponseCode;
	final String expectedPattern;
	final int timeoutInSeconds;
	final int maxTrial;
	final int trialIdle;

	HealthCheckConfig(String url, int expectedResponseCode, String expectedPattern,
	                  int timeoutInSeconds, int maxTrial, int trialIdle) {
		this.url = url;
		this.expectedResponseCode = expectedResponseCode;
		this.expectedPattern = expectedPattern;
		this.timeoutInSeconds = timeoutInSeconds;
		this.maxTrial = maxTrial;
		this.trialIdle = trialIdle;
	}

	@Override
	public String toString() {
		return "HealthCheckConfig{" +
				"url='" + url + '\'' +
				", expectedResponseCode=" + expectedResponseCode +
				", expectedPattern='" + expectedPattern + '\'' +
				", timeoutInSeconds=" + timeoutInSeconds +
				", maxTrial=" + maxTrial +
				", trialIdle=" + trialIdle +
				'}';
	}
}
