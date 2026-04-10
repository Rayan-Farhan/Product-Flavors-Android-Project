# Product Flavors Android Project

## Overview
A comprehensive Android project demonstrating the use of **Product Flavors** to build multiple app variants from a single codebase. This project showcases best practices for managing four distinct social media application variants (Facebook, Twitter, WhatsApp, and Discord) with different configurations, branding, and resource sets across multiple build variants.

## Project Description
This project illustrates how to efficiently manage and distribute multiple versions of an Android application using Gradle's Product Flavors feature. It provides a practical, real-world example of building four distinct social media app flavors with different package IDs and resources all from a single shared codebase. This approach enables maintaining multiple apps with shared core functionality while keeping them completely separate during development and distribution.

## Project Flavors
The project defines **4 distinct product flavors** in the "apps" dimension:

- **Facebook** - Social networking variant with application ID suffix `.facebook`
- **Twitter** - Social media variant with application ID suffix `.twitter`
- **WhatsApp** - Messaging variant with application ID suffix `.whatsapp`
- **Discord** - Community chat variant with application ID suffix `.discord`

Each flavor can have its own resources, source code implementations, and configurations for building completely independent applications.

## Android Concepts Utilized

### 1. **Product Flavors**
- Multiple app variants built from the same source code
- Flavor-specific dimensions for organizational structure
- Flavor-specific resources, code, and dependencies

### 2. **Build Types**
- Debug builds for development and testing
- Release builds for production distribution
- Custom build types with specific configurations

### 3. **Gradle Build System**
- Kotlin DSL (build.gradle.kts) for modern build configuration
- Flavor dimensions for organizational structure
- Application ID customization through `applicationIdSuffix`
- Dependency management with version catalog (libs)

### 4. **Resource Customization**
- Flavor-specific drawable resources
- Flavor-specific string resources for localization and branding
- Flavor-specific layouts and configurations
- Resource merging and override mechanisms

### 5. **Manifest Merging**
- Flavor-specific AndroidManifest.xml configurations
- Package name variations across flavors
- Application ID customization per flavor

### 6. **Dependency Management**
- Flavor-specific libraries and dependencies
- Conditional feature inclusion based on flavor
- Version management for multi-variant builds

### 7. **View Binding**
- Build feature for type-safe view references
- Eliminates need for findViewById() calls
- Enabled across all build variants

## Project Structure
```
Flavors_Project/
├── app/
│   ├── src/
│   │   ├── main/              # Shared source code and resources
│   │   ├── facebook/          # Facebook flavor specific resources
│   │   ├── twitter/           # Twitter flavor specific resources
│   │   ├── whatsapp/          # WhatsApp flavor specific resources
│   │   ├── discord/           # Discord flavor specific resources
│   │   ├── debug/             # Debug build type configurations
│   │   ├── test/              # Unit tests
│   │   └── androidTest/       # Instrumented tests
│   ├── build.gradle.kts       # Build configuration with flavors
│   ├── proguard-rules.pro     # ProGuard rules for release builds
│   └── .gitignore
├── gradle/                    # Gradle wrapper and configuration
├── build.gradle.kts           # Root build configuration
├── settings.gradle.kts        # Gradle settings
├── local.properties           # Local SDK path configuration
└── README.md
```