## Global Loader Overlay
[![Kotlin](https://img.shields.io/badge/Kotlin-1.9-blue?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![API](https://img.shields.io/badge/API-24%2B-orange)](#)

A lightweight and easy-to-use **Android Kotlin library** that provides a **global loading overlay** for Activities and Fragments.
It blocks user interaction and displays a customizable loader while background operations are running.

Perfect for **API calls, data loading, authentication, or any long running task.**

---

### Features

*  **Global Loader Overlay** – Show loader anywhere in your app
*  **Customizable Loader Color**
*  **Customizable Background Overlay**
*  **Simple API**
*  **Lightweight**
*  **Blocks user interaction during loading**
*  Works with **any Activity**

---

### Preview

<img src="assets/img.png" width="320" />

---


## Installation

### Step 1: Add JitPack

```gradle
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}
```

### Step 2: Add Dependency

```gradle
dependencies {
	        implementation 'com.github.Excelsior-Technologies-Community:Android_GlobalLoaderOverlay:Tag'
	}
```

---

## Usage

### Show Loader

```kotlin
GlobalLoader.show(this)
```

---

### Hide Loader

```kotlin
GlobalLoader.hide()
```

---

### Customization

You can customize the loader appearance easily.

### Change Loader Color

```kotlin
GlobalLoader.setLoaderColor(Color.RED)
```

---

### Change Background Overlay

```kotlin
GlobalLoader.setBackgroundColor(Color.parseColor("#99000000"))
```

---

### Example

```kotlin
GlobalLoader.setLoaderColor(Color.WHITE)
GlobalLoader.setBackgroundColor(Color.parseColor("#99000000"))

GlobalLoader.show(this)

// Perform your task

GlobalLoader.hide()
```

---

### Customization Options

| Feature            | Method                 |
| ------------------ | ---------------------- |
| Loader Color       | `setLoaderColor()`     |
| Background Overlay | `setBackgroundColor()` |
| Show Loader        | `show(activity)`       |
| Hide Loader        | `hide()`               |

---

### Example Use Case

```kotlin
fun fetchData() {

    GlobalLoader.show(this)

    api.getData().enqueue(object : Callback<Data> {

        override fun onResponse(call: Call<Data>, response: Response<Data>) {
            GlobalLoader.hide()
        }

        override fun onFailure(call: Call<Data>, t: Throwable) {
            GlobalLoader.hide()
        }

    })
}
```

---

### License

```
MIT License

Copyright (c) 2025 Excelsior Technologies 

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```
