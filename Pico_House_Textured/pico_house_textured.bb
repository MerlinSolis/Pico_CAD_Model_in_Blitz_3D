



AppTitle "Pico Textured House"
Const screen_width = 800 : Const screen_height = 600
Graphics3D screen_width,screen_height,0,2

InitDX7Hack()
DisableTextureFilters()



Const fps_cap = 60
fps_timer = CreateTimer(fps_cap)

light = CreateLight()
camera = CreateCamera()
CameraViewport camera,0,0,screen_width,screen_height
PositionEntity camera,0,2,-2
RotateEntity camera,30,0,0

textured_pico_house = LoadMesh("Pico_Textured_House_Blitz.b3d")
PositionEntity textured_pico_house,0,0,2
house_texture = LoadTexture("texturedhouse_tex.png")
EntityTexture textured_pico_house,house_texture


angle = 0
angle_speed = 2


CameraClsColor camera,0,0,0
Const ESC_KEY = 1
run = True
While run
	WaitTimer(fps_timer)
	If KeyHit(ESC_KEY) Then
		run = False
	EndIf
	
	RotateEntity textured_pico_house,0,angle,0
	
	angle = angle + angle_speed
	If angle > 360 Then
		angle = 0
	EndIf
	
	UpdateWorld
	RenderWorld
	
	
	
	Flip
Wend
FlushKeys
WaitKey
End


Const D3DTSS_MAGFILTER = 16
Const D3DTSS_MINFILTER = 17
Const D3DTSS_MIPFILTER = 18
;Const D3DTSS_MIPMAPLODBIAS = 19
;Const D3DTSS_MAXMIPLEVEL = 20

Const D3DTEXF_NONE = 0 
Const D3DTEXF_POINT = 1
Const D3DTEXF_LINEAR = 2

Function InitDX7Hack()
	DX7DBF_SetSystemProperties( SystemProperty("Direct3D7"), SystemProperty("Direct3DDevice7"), SystemProperty("DirectDraw7"), SystemProperty("AppHWND"), SystemProperty("AppHINSTANCE") )
End Function

Function DisableTextureFilters()
	;DX7DBF_SetMipmapLODBias( -10.0, 0 )
	For Level = 0 To 7
		DX7DBF_SetTextureStageState( Level, D3DTSS_MAGFILTER, D3DTEXF_POINT )
		DX7DBF_SetTextureStageState( Level, D3DTSS_MINFILTER, D3DTEXF_POINT )
		DX7DBF_SetTextureStageState( Level, D3DTSS_MIPFILTER, D3DTEXF_POINT  )
	Next
End Function
;~IDEal Editor Parameters:
;~C#Blitz3D