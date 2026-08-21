package com.example.structure

class StructureFileDemo {
}


/***
 *  Structure
app/
└── src/main/java/com/example/app/

├── data/
│   ├── api/
│   │   └── ApiService.kt
│   │
│   ├── model/
│   │   └── User.kt
│   │
│   └── repository/
│       └── UserRepository.kt
│
├── ui/
│   └── user/
│       ├── UserActivity.kt
│       ├── UserViewModel.kt
│       └── UserAdapter.kt
│
└── utils/
    └── Constants.kt
 ***/

/*** PROMPT ***/

/***

Create a complete Android project in Kotlin using XML layouts and MVVM architecture.

Use exactly this package structure:

app/src/main/java/com/example/app/
├── data/
│   ├── api/
│   │   └── ApiService.kt
│   ├── model/
│   │   └── User.kt
│   └── repository/
│       └── UserRepository.kt
├── ui/
│   └── user/
│       ├── UserActivity.kt
│       ├── UserViewModel.kt
│       └── UserAdapter.kt
└── utils/
└── Constants.kt

Requirements:
- Use Retrofit for API calls.
- Use MVVM: Activity → ViewModel → Repository → ApiService.
- Use Coroutines and MutableLiveData/LiveData for API state.
- Fetch users from the given API and display them in RecyclerView.
- Handle Loading, Success, Empty and Error states.
- Use ViewBinding.
- Keep the code simple, clean and interview/practical-task friendly.
- Add all required Gradle dependencies and AndroidManifest configuration.
- Create the required XML layouts.
- The project must compile and run without errors.
- Do not add unnecessary architecture layers or extra packages.
- Explain briefly how to run the project.

API: <PASTE_API_URL_HERE>

        **/