package com.azamov

import org.springframework.context.annotation.AnnotationConfigApplicationContext

fun main(args: Array<String>) {
    val applicationContext = AnnotationConfigApplicationContext(MyConfig::class.java)
    val bean = applicationContext.getBean(MyBean::class.java)
    bean.hi()
}

