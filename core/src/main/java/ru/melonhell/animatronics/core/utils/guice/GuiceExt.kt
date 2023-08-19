package ru.melonhell.animatronics.core.utils.guice

import com.google.inject.Injector
import com.google.inject.Key

inline fun <reified T> Injector.getInstance(): T = getInstance(object : Key<T>() {})