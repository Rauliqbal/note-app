<%-- 
    Document   : edit
    Created on : Oct 27, 2025, 1:03:41 PM
    Author     : Rauliqbal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Edit Note</title>
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-100 min-h-screen flex items-center justify-center">

        <div class="bg-white p-8 rounded shadow-md w-full max-w-md">
            <h2 class="text-2xl font-bold mb-6 text-center">Edit Note</h2>

            <form action="edit" method="post" class="space-y-4">
                <input type="hidden" name="id" value="${note.id}"/>
                <div>
                    <label class="block text-gray-700 font-semibold">Title:</label>
                    <input type="text" name="title" value="${note.title}" required
                           class="w-full px-4 py-2 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400"/>
                </div>

                <div>
                    <label class="block text-gray-700 font-semibold">Content:</label>
                    <textarea name="content" rows="5" required
                              class="w-full px-4 py-2 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400">${note.content}</textarea>
                </div>

                <div class="flex justify-between items-center">
                    <button type="submit"
                            class="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600 transition">Update</button>
                    <a href="notes" class="text-gray-500 hover:underline">Cancel</a>
                </div>
            </form>
        </div>

    </body>
</html>
