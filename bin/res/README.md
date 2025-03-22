# Resources Directory

This directory contains resources used by the VanBites application, such as:

- Icons for the UI
- Background images
- Other static resources

## Required Resources

The application currently looks for the following resources:

- `restaurant_icon.png` - Used for restaurant list items

If these resources are missing, the application will still function but may not display icons correctly.

## Adding Resources

To add new resources:

1. Place the resource files in this directory
2. Reference them in the code using `getClass().getResource("/res/filename.ext")` 