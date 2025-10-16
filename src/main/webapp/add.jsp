<%-- 
    Document   : note-add
    Created on : Oct 16, 2025, 2:35:10 PM
    Author     : Rauliqbal
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <script src="https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"></script>
        <title>JSP Page</title>
    </head>
    <body class="bg-gray-100">
        <main class="max-w-5xl mx-auto mt-20 ">

            <h1>Add Note</h1>


            <form action="add" method="post" class="space-y-4">
                <div>
                    <label class="block text-gray-700 font-semibold">Title:</label>
                    <input type="text" name="title" required
                           class="w-full px-4 py-2 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400"/>
                </div>

                <div>
                    <label class="block text-gray-700 font-semibold">Content:</label>
                    <textarea name="content" rows="5" required
                              class="w-full px-4 py-2 border rounded focus:outline-none focus:ring-2 focus:ring-blue-400"></textarea>
                </div>

                <div class="flex justify-between items-center">
                    <button type="submit"
                            class="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600 transition">Save</button>
                    <a href="notes" class="text-gray-500 hover:underline">Cancel</a>
                </div>
            </form>
        </main>
    </body>
</html>
