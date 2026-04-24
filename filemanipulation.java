def sort_words_in_file(input_filename, output_filename, unique=False):
    try:
        # 1. Read the file content
        with open(input_filename, 'r') as file:
            # .read().split() automatically handles spaces and newlines
            word_array = file.read().split()

        # 2. Process the list
        if unique:
            # Set removes duplicates, then we convert back to a list
            word_array = list(set(word_array))
        
        # Sort the array (alphabetical order)
        word_array.sort()

        # 3. Write the sorted list to a new file
        with open(output_filename, 'w') as file:
            for word in word_array:
                file.write(f"{word}\n")
        
        print(f"Success! Sorted list saved to {output_filename}")

    except FileNotFoundError:
        print("Error: The source file was not found.")

# Usage
sort_words_in_file('input.txt', 'sorted_output.txt', unique=False)
