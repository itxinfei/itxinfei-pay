package com.itxinfei.pay.common.util;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Pattern;

public class PaymentUtil {

	private static final Pattern pattern = Pattern.compile("SJPAY(,\\S+){4}");
	private static final String ITXINFEI_PAY_PREFIX = "SJ";

	public static boolean checkPayOrderAttach(String attach) {
		if (StringUtils.isBlank(attach)) {
			return false;
		}
		return pattern.matcher(attach).matches();
	}

	public static String genUniquePayOrderNo() {
		return ITXINFEI_PAY_PREFIX + WorkId();
	}

	public static String WorkId() {
		long id = IdWorkerUtils.getInstance().nextId();
		return String.valueOf(id);
	}

}
