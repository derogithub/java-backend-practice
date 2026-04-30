package day1;

import java.util.Arrays;

/**
 * 题目 3：抽象类 vs 接口设计题
 * 设计一个“支付系统”。
 *
 * 要求：
 *
 * 所有支付方式都有：
 *
 * pay()
 * refund()
 * 微信支付和支付宝支付：
 *
 * 都有日志打印能力
 * 某些支付支持“分期付款”
 *
 * 请：
 *
 * 合理使用接口
 * 合理使用抽象类
 * 体现扩展性
 * 要求：
 *
 * 结构清晰
 * 不要乱继承
 * 思考：哪些用接口，哪些用抽象类？
 */
public class Subject3 {

    public static void main(String[] args) {
        System.out.println("-----自写版-----");
        WeixinPay weixin = new WeixinPay();
        weixin.pay();
        weixin.refund();
        weixin.log();

        AliPay aliPay = new AliPay();
        aliPay.pay();
        aliPay.refund();
        aliPay.log();
        aliPay.fenqi();

        System.out.println("-----优化版-----");
        WeixinPayNew weixinNew = new WeixinPayNew();
        weixinNew.pay();
        weixinNew.refund();

        AliPayNew aliPayNew = new AliPayNew();
        aliPayNew.pay();
        aliPayNew.refund();
        aliPayNew.fenqi();

    }
}

interface Pay {
    public void pay();
    public void refund();
}

interface FenQiPay {
    public void fenqi();
}

abstract class PayFather {
    public void log() {
        System.out.println("payUtil log");
    }
}

class WeixinPay extends PayFather implements Pay {

    public WeixinPay() {
    }

    @Override
    public void pay() {
        System.out.println("weixin pay");
    }

    @Override
    public void refund() {
        System.out.println("weixin refund");
    }
}

class AliPay extends PayFather implements Pay, FenQiPay {

    @Override
    public void pay() {
        System.out.println("ali pay");
    }

    @Override
    public void refund() {
        System.out.println("ali refund");
    }

    @Override
    public void fenqi() {
        System.out.println("ali fenqi");
    }
}

//----------------------优化版---------------------ab

abstract class AbstractPay implements Pay {
    public void log(String msg) {
        System.out.println("LOG " + msg);
    }
}

class WeixinPayNew extends AbstractPay {

    @Override
    public void pay() {
        log("weixin pay");
    }

    @Override
    public void refund() {
        log("weixin refund");
    }
}

class AliPayNew extends AbstractPay implements FenQiPay {

    @Override
    public void pay() {
        log("ali pay");
    }

    @Override
    public void refund() {
        log("ali refund");
    }

    @Override
    public void fenqi() {
        log("ali fenqi");
    }
}