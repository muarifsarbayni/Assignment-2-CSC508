# Assignment-2-CSC508

# CSC508 – Assignment 2: Solar Energy Installation Registry (Case 1)

This repository contains the Java implementation for **CSC508 (Data Structures) – Assignment 2, Case 1 (Solar Energy Installation Registry)** from Appendix 1.

## Overview

The application is a command-line registry system that manages solar energy installation records using a custom **Binary Search Tree (BST)** keyed by `installationID`, implemented with standard Java and recursive algorithms without built-in Java collection classes.

- **Tree Node (`TreeNode`):** Stores the `SolarInstallation` record, `left` and `right` child references, and handles recursive duplicate-free insertion (`insert`).
- **BST Registry (`BSTSolarRegistry`):** Manages the `root` pointer and coordinates recursive operations via public wrapper methods and private `*Rec` helper methods with explicit base and recursive cases.

## Installation Attributes

Each `SolarInstallation` record stores:
- `installationID` – Unique installation identifier (BST key)
- `ownerName` – Name of the installation owner
- `location` – Installation site location
- `capacityKw` – System capacity in kilowatts (`double`)
- `status` – Operational status (e.g., `Active`, `Pending`, or `Maintenance`)

## Operations

- **Compulsory:** Insert (no duplicate IDs), search with visited path tracking, in-order traversal (ascending by ID), count total installations, and range query within `[minID .. maxID]` with range validation.
- **Additional:** Tree height (edge-based), leaf node count, and count of installations above a threshold ID.

## Project Structure

```text
src/
├── SolarInstallation.java # Record model class, getters/setters, and formatted toString()
├── TreeNode.java          # BST node structure and recursive insert logic
├── BSTSolarRegistry.java  # BST wrapper and private recursive helper methods
└── SolarRegistryApp.java  # Main CLI menu, sample seed data, and input handling
